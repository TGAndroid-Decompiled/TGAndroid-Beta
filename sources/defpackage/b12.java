package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class b12 extends FrameLayout implements wa4 {
    public static final int[] s = {2131232194, 2131232532, 2131231767, 2131232696, 2131231855, 2131232532, 2131232532};
    public final String[] a;
    public final nvb b;
    public final em0 c;
    public final nm0 d;
    public final f27[] e;
    public final a12[] f;
    public a61 h;
    public b61 n;
    public int r;

    public b12(Context context, nvb nvbVar, em0 em0Var, nm0 nm0Var) {
        super(context);
        this.a = new String[]{fg6.M0(2131753938, null), fg6.M0(2131754810, null), fg6.M0(2131754837, null), fg6.M0(2131754785, null), fg6.M0(2131754799, null), fg6.M0(2131754773, null), fg6.M0(2131754774, null)};
        this.e = new f27[7];
        this.f = new a12[7];
        this.r = 83;
        this.d = nm0Var;
        this.c = em0Var;
        this.b = nvbVar;
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            f27[] f27VarArr = this.e;
            if (i2 < f27VarArr.length) {
                f27 f27Var = f27VarArr[i2];
                if (f27Var != null) {
                    jw1 jw1Var = (jw1) f27Var.b;
                    float f2 = ((in0) f27Var.c).e;
                    float f3 = ((in0) f27Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    jw1Var.setVisibility(i);
                    jw1Var.setAlpha(f2);
                    jw1Var.setScaleX(ul.T1(0.7f, 1.0f, f2));
                    jw1Var.setScaleY(ul.T1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        jw1Var.setTranslationY(((1.0f - f2) * ul.M(80.0f)) - f);
                    }
                    f += (ul.M((f3 * 10.0f) + 10.0f) + ul.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final a12 b(int i) {
        a12[] a12VarArr = this.f;
        if (a12VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            a12VarArr[i] = obj;
        }
        return a12VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        f27 f27Var = this.e[i];
        if (f27Var != null) {
            ((jw1) f27Var.b).a(i2, z);
            in0 in0Var = (in0) f27Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            in0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        f27 f27Var = this.e[1];
        if (f27Var != null) {
            ((jw1) f27Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        f27[] f27VarArr = this.e;
        f27 f27Var = f27VarArr[i];
        if (f27Var == null && !z) {
            return;
        }
        if (f27Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = n63.h;
                j = 300;
            } else {
                interpolator = no.a;
                j = 280;
            }
            in0 in0Var = new in0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = n63.h;
                j2 = 300;
            } else {
                interpolator2 = no.a;
                j2 = 280;
            }
            in0 in0Var2 = new in0(i6, this, interpolator2, j2, false);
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
            nvb nvbVar = this.b;
            jw1 jw1Var = new jw1(context, nvbVar);
            iw1 d = iw1.d(context, this.d, this.c, nvbVar, i8, i7);
            jw1Var.b = d;
            jw1Var.addView(d, n0f.e(i2, i2, 80));
            d.setIconPadding(ul.M(2.0f));
            b7f.b(jw1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            jw1Var.setPivotX(ul.M(f));
            jw1Var.setPivotY(ul.M(f + 8.0f));
            jw1Var.setVisibility(8);
            jw1Var.setContentDescription(this.a[i]);
            jw1Var.setOnClickListener(new kb(this, i, (byte) 2));
            jw1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    nn1 nn1Var;
                    boolean z3;
                    String M0;
                    b61 b61Var = b12.this.n;
                    if (b61Var != null) {
                        gw1 gw1Var = ((nm1) b61Var).b;
                        byte b = i;
                        if (b == 2) {
                            nn1Var = new nn1(gw1Var, (byte) 1);
                            z3 = true;
                        } else if (b == 3) {
                            nn1Var = new nn1(gw1Var, (byte) 2);
                            z3 = false;
                        } else if (b == 4) {
                            nn1Var = new nn1(gw1Var, (byte) 3);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = gw1Var.getParentActivity();
                        fp5 parentLayout = gw1Var.getParentLayout();
                        uu1 uu1Var = gw1Var.m1;
                        nvb resourceProvider = gw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(ul.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(ul.M(200.0f));
                        if (!z3) {
                            M0 = fg6.M0(2131746047, null);
                        } else if (z3) {
                            M0 = fg6.M0(2131746049, null);
                        } else {
                            M0 = fg6.M0(2131746048, null);
                        }
                        c8Var.k(M0, 2131232364, null);
                        c8Var.setOnClickListener(new hn3(nn1Var, (byte) 7));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        wqc.b(view, uu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + ul.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (ul.Q1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(uu1Var, 51, (int) width, (int) measuredHeight);
                        gw1Var.i9 = o8Var;
                        gw1Var.x6(gw1Var.y1, false);
                        gw1Var.i9.setOnDismissListener(new z6(gw1Var, (byte) 2));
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
                iw1 iw1Var = jw1Var.b;
                iw1Var.h = -1.0f;
                iw1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                jw1Var.d = true;
                g03 g03Var = jw1Var.c;
                if (g03Var != null) {
                    g03Var.setReverse(true);
                }
            }
            addView(jw1Var, n0f.e(i2, i2 + 8, this.r));
            f27VarArr[i] = new f27(jw1Var, in0Var, in0Var2, false, (byte) 18);
            a12 a12Var = this.f[i];
            if (a12Var != null) {
                jw1Var.a(a12Var.a, false);
                in0Var.a(false, false);
                if (a12Var.a <= 0) {
                    z3 = false;
                }
                in0Var2.a(z3, false);
                jw1Var.c(a12Var.b, false);
                jw1Var.b(a12Var.c, false);
            }
            a();
        }
        ((in0) f27VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            f27[] f27VarArr = this.e;
            if (i2 < f27VarArr.length && f27VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(a61 a61Var) {
        this.h = a61Var;
    }

    public void setOnLongClickListener(b61 b61Var) {
        this.n = b61Var;
    }

    @Override
    public final void J(float f, int i) {
    }
}
