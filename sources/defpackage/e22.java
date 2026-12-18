package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class e22 extends FrameLayout implements df4 {
    public static final int[] s = {2131232200, 2131232538, 2131231772, 2131232702, 2131231860, 2131232538, 2131232538};
    public final String[] a;
    public final f6c b;
    public final an0 c;
    public final jn0 d;
    public final p97[] e;
    public final d22[] f;
    public z61 h;
    public a71 n;
    public int r;

    public e22(Context context, f6c f6cVar, an0 an0Var, jn0 jn0Var) {
        super(context);
        this.a = new String[]{on6.M0(2131753938, null), on6.M0(2131754810, null), on6.M0(2131754837, null), on6.M0(2131754785, null), on6.M0(2131754799, null), on6.M0(2131754773, null), on6.M0(2131754774, null)};
        this.e = new p97[7];
        this.f = new d22[7];
        this.r = 83;
        this.d = jn0Var;
        this.c = an0Var;
        this.b = f6cVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            p97[] p97VarArr = this.e;
            if (i2 < p97VarArr.length && p97VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            p97[] p97VarArr = this.e;
            if (i2 < p97VarArr.length) {
                p97 p97Var = p97VarArr[i2];
                if (p97Var != null) {
                    dx1 dx1Var = (dx1) p97Var.b;
                    float f2 = ((fo0) p97Var.c).e;
                    float f3 = ((fo0) p97Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    dx1Var.setVisibility(i);
                    dx1Var.setAlpha(f2);
                    dx1Var.setScaleX(cm.U1(0.7f, 1.0f, f2));
                    dx1Var.setScaleY(cm.U1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        dx1Var.setTranslationY(((1.0f - f2) * cm.M(80.0f)) - f);
                    }
                    f += (cm.M((f3 * 10.0f) + 10.0f) + cm.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final d22 b(int i) {
        d22[] d22VarArr = this.f;
        if (d22VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            d22VarArr[i] = obj;
        }
        return d22VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        p97 p97Var = this.e[i];
        if (p97Var != null) {
            ((dx1) p97Var.b).a(i2, z);
            fo0 fo0Var = (fo0) p97Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            fo0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        p97 p97Var = this.e[1];
        if (p97Var != null) {
            ((dx1) p97Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        p97[] p97VarArr = this.e;
        p97 p97Var = p97VarArr[i];
        if (p97Var == null && !z) {
            return;
        }
        if (p97Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = i83.h;
                j = 300;
            } else {
                interpolator = wo.a;
                j = 280;
            }
            fo0 fo0Var = new fo0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = i83.h;
                j2 = 300;
            } else {
                interpolator2 = wo.a;
                j2 = 280;
            }
            fo0 fo0Var2 = new fo0(i6, this, interpolator2, j2, false);
            if (i == 0) {
                i2 = 50;
                i3 = 32;
            } else {
                i2 = 56;
                i3 = 48;
            }
            int i7 = i3;
            Context context = getContext();
            int i8 = s[i];
            f6c f6cVar = this.b;
            dx1 dx1Var = new dx1(context, f6cVar);
            cx1 d = cx1.d(context, this.d, this.c, f6cVar, i8, i7);
            dx1Var.b = d;
            dx1Var.addView(d, zdf.e(i2, i2, 80));
            d.setIconPadding(cm.M(2.0f));
            nkf.b(dx1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            dx1Var.setPivotX(cm.M(f));
            dx1Var.setPivotY(cm.M(f + 8.0f));
            dx1Var.setVisibility(8);
            dx1Var.setContentDescription(this.a[i]);
            dx1Var.setOnClickListener(new lb(this, i, (byte) 2));
            dx1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    ko1 ko1Var;
                    boolean z3;
                    String M0;
                    a71 a71Var = e22.this.n;
                    if (a71Var != null) {
                        zw1 zw1Var = ((jn1) a71Var).b;
                        byte b = i;
                        if (b == 2) {
                            ko1Var = new ko1(zw1Var, (byte) 1);
                            z3 = true;
                        } else if (b == 3) {
                            ko1Var = new ko1(zw1Var, (byte) 2);
                            z3 = false;
                        } else if (b == 4) {
                            ko1Var = new ko1(zw1Var, (byte) 3);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = zw1Var.getParentActivity();
                        aw5 parentLayout = zw1Var.getParentLayout();
                        nv1 nv1Var = zw1Var.p1;
                        f6c resourceProvider = zw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(cm.M(200.0f));
                        if (!z3) {
                            M0 = on6.M0(2131745978, null);
                        } else if (z3) {
                            M0 = on6.M0(2131745980, null);
                        } else {
                            M0 = on6.M0(2131745979, null);
                        }
                        c8Var.k(M0, 2131232370, null);
                        c8Var.setOnClickListener(new lq3(ko1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        s3d.b(view, nv1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + cm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (cm.R1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(nv1Var, 51, (int) width, (int) measuredHeight);
                        zw1Var.m9 = o8Var;
                        zw1Var.D6(zw1Var.B1, false);
                        zw1Var.m9.setOnDismissListener(new z6(zw1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                    return false;
                }
            });
            if (i == 6) {
                cx1 cx1Var = dx1Var.b;
                cx1Var.h = -1.0f;
                cx1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                dx1Var.d = true;
                a23 a23Var = dx1Var.c;
                if (a23Var != null) {
                    a23Var.setReverse(true);
                }
            }
            addView(dx1Var, zdf.e(i2, i2 + 8, this.r));
            p97VarArr[i] = new p97(dx1Var, fo0Var, fo0Var2, false, (byte) 21);
            d22 d22Var = this.f[i];
            if (d22Var != null) {
                dx1Var.a(d22Var.a, false);
                fo0Var.a(false, false);
                if (d22Var.a <= 0) {
                    z3 = false;
                }
                fo0Var2.a(z3, false);
                dx1Var.c(d22Var.b, false);
                dx1Var.b(d22Var.c, false);
            }
            a();
        }
        ((fo0) p97VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(z61 z61Var) {
        this.h = z61Var;
    }

    public void setOnLongClickListener(a71 a71Var) {
        this.n = a71Var;
    }

    @Override
    public final void z0(float f, int i) {
    }
}
