package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class v02 extends FrameLayout implements nb4 {
    public static final int[] s = {2131232200, 2131232538, 2131231772, 2131232702, 2131231860, 2131232538, 2131232538};
    public final String[] a;
    public final k0c b;
    public final jm0 c;
    public final sm0 d;
    public final b57[] e;
    public final u02[] f;
    public f61 h;
    public g61 n;
    public int r;

    public v02(Context context, k0c k0cVar, jm0 jm0Var, sm0 sm0Var) {
        super(context);
        this.a = new String[]{wi6.M0(2131753938, null), wi6.M0(2131754810, null), wi6.M0(2131754837, null), wi6.M0(2131754785, null), wi6.M0(2131754799, null), wi6.M0(2131754773, null), wi6.M0(2131754774, null)};
        this.e = new b57[7];
        this.f = new u02[7];
        this.r = 83;
        this.d = sm0Var;
        this.c = jm0Var;
        this.b = k0cVar;
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            b57[] b57VarArr = this.e;
            if (i2 < b57VarArr.length) {
                b57 b57Var = b57VarArr[i2];
                if (b57Var != null) {
                    dw1 dw1Var = (dw1) b57Var.b;
                    float f2 = ((mn0) b57Var.c).e;
                    float f3 = ((mn0) b57Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    dw1Var.setVisibility(i);
                    dw1Var.setAlpha(f2);
                    dw1Var.setScaleX(bm.V1(0.7f, 1.0f, f2));
                    dw1Var.setScaleY(bm.V1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        dw1Var.setTranslationY(((1.0f - f2) * bm.M(80.0f)) - f);
                    }
                    f += (bm.M((f3 * 10.0f) + 10.0f) + bm.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final u02 b(int i) {
        u02[] u02VarArr = this.f;
        if (u02VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            u02VarArr[i] = obj;
        }
        return u02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        b57 b57Var = this.e[i];
        if (b57Var != null) {
            ((dw1) b57Var.b).a(i2, z);
            mn0 mn0Var = (mn0) b57Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            mn0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        b57 b57Var = this.e[1];
        if (b57Var != null) {
            ((dw1) b57Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        b57[] b57VarArr = this.e;
        b57 b57Var = b57VarArr[i];
        if (b57Var == null && !z) {
            return;
        }
        if (b57Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = a73.h;
                j = 300;
            } else {
                interpolator = vo.a;
                j = 280;
            }
            mn0 mn0Var = new mn0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = a73.h;
                j2 = 300;
            } else {
                interpolator2 = vo.a;
                j2 = 280;
            }
            mn0 mn0Var2 = new mn0(i6, this, interpolator2, j2, false);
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
            k0c k0cVar = this.b;
            dw1 dw1Var = new dw1(context, k0cVar);
            cw1 d = cw1.d(context, this.d, this.c, k0cVar, i8, i7);
            dw1Var.b = d;
            dw1Var.addView(d, o6f.e(i2, i2, 80));
            d.setIconPadding(bm.M(2.0f));
            cdf.b(dw1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            dw1Var.setPivotX(bm.M(f));
            dw1Var.setPivotY(bm.M(f + 8.0f));
            dw1Var.setVisibility(8);
            dw1Var.setContentDescription(this.a[i]);
            dw1Var.setOnClickListener(new lb(this, i, (byte) 2));
            dw1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    an1 an1Var;
                    boolean z3;
                    String M0;
                    g61 g61Var = v02.this.n;
                    if (g61Var != null) {
                        zv1 zv1Var = ((km1) g61Var).b;
                        byte b = i;
                        if (b == 2) {
                            an1Var = new an1(zv1Var, (byte) 2);
                            z3 = true;
                        } else if (b == 3) {
                            an1Var = new an1(zv1Var, (byte) 3);
                            z3 = false;
                        } else if (b == 4) {
                            an1Var = new an1(zv1Var, (byte) 4);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = zv1Var.getParentActivity();
                        tr5 parentLayout = zv1Var.getParentLayout();
                        nu1 nu1Var = zv1Var.n1;
                        k0c resourceProvider = zv1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(bm.M(200.0f));
                        if (!z3) {
                            M0 = wi6.M0(2131745964, null);
                        } else if (z3) {
                            M0 = wi6.M0(2131745966, null);
                        } else {
                            M0 = wi6.M0(2131745965, null);
                        }
                        c8Var.k(M0, 2131232370, null);
                        c8Var.setOnClickListener(new xn3(an1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        rwc.b(view, nu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + bm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (bm.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(nu1Var, 51, (int) width, (int) measuredHeight);
                        zv1Var.k9 = o8Var;
                        zv1Var.w6(zv1Var.z1, false);
                        zv1Var.k9.setOnDismissListener(new z6(zv1Var, (byte) 2));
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
                cw1 cw1Var = dw1Var.b;
                cw1Var.h = -1.0f;
                cw1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                dw1Var.d = true;
                s03 s03Var = dw1Var.c;
                if (s03Var != null) {
                    s03Var.setReverse(true);
                }
            }
            addView(dw1Var, o6f.e(i2, i2 + 8, this.r));
            b57VarArr[i] = new b57(dw1Var, mn0Var, mn0Var2, false, (byte) 18);
            u02 u02Var = this.f[i];
            if (u02Var != null) {
                dw1Var.a(u02Var.a, false);
                mn0Var.a(false, false);
                if (u02Var.a <= 0) {
                    z3 = false;
                }
                mn0Var2.a(z3, false);
                dw1Var.c(u02Var.b, false);
                dw1Var.b(u02Var.c, false);
            }
            a();
        }
        ((mn0) b57VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(f61 f61Var) {
        this.h = f61Var;
    }

    public void setOnLongClickListener(g61 g61Var) {
        this.n = g61Var;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            b57[] b57VarArr = this.e;
            if (i2 < b57VarArr.length && b57VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}
