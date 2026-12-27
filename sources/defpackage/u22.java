package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class u22 extends FrameLayout implements ag4 {
    public static final int[] s = {2131232201, 2131232539, 2131231773, 2131232703, 2131231861, 2131232539, 2131232539};
    public final String[] a;
    public final krd b;
    public final xn0 c;
    public final go0 d;
    public final ta7[] e;
    public final t22[] f;
    public t71 h;
    public u71 n;
    public int r;

    public u22(Context context, krd krdVar, xn0 xn0Var, go0 go0Var) {
        super(context);
        this.a = new String[]{qo6.M0(2131753906, null), qo6.M0(2131754810, null), qo6.M0(2131754837, null), qo6.M0(2131754785, null), qo6.M0(2131754799, null), qo6.M0(2131754773, null), qo6.M0(2131754774, null)};
        this.e = new ta7[7];
        this.f = new t22[7];
        this.r = 83;
        this.d = go0Var;
        this.c = xn0Var;
        this.b = krdVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ta7[] ta7VarArr = this.e;
            if (i2 < ta7VarArr.length && ta7VarArr[i2] != null) {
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
            ta7[] ta7VarArr = this.e;
            if (i2 < ta7VarArr.length) {
                ta7 ta7Var = ta7VarArr[i2];
                if (ta7Var != null) {
                    vx1 vx1Var = (vx1) ta7Var.b;
                    float f2 = ((bp0) ta7Var.c).e;
                    float f3 = ((bp0) ta7Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    vx1Var.setVisibility(i);
                    vx1Var.setAlpha(f2);
                    vx1Var.setScaleX(an.V1(0.7f, 1.0f, f2));
                    vx1Var.setScaleY(an.V1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        vx1Var.setTranslationY(((1.0f - f2) * an.M(80.0f)) - f);
                    }
                    f += (an.M((f3 * 10.0f) + 10.0f) + an.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final t22 b(int i) {
        t22[] t22VarArr = this.f;
        if (t22VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            t22VarArr[i] = obj;
        }
        return t22VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        ta7 ta7Var = this.e[i];
        if (ta7Var != null) {
            ((vx1) ta7Var.b).a(i2, z);
            bp0 bp0Var = (bp0) ta7Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bp0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        ta7 ta7Var = this.e[1];
        if (ta7Var != null) {
            ((vx1) ta7Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        ta7[] ta7VarArr = this.e;
        ta7 ta7Var = ta7VarArr[i];
        if (ta7Var == null && !z) {
            return;
        }
        if (ta7Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = d93.h;
                j = 300;
            } else {
                interpolator = up.a;
                j = 280;
            }
            bp0 bp0Var = new bp0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = d93.h;
                j2 = 300;
            } else {
                interpolator2 = up.a;
                j2 = 280;
            }
            bp0 bp0Var2 = new bp0(i6, this, interpolator2, j2, false);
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
            krd krdVar = this.b;
            vx1 vx1Var = new vx1(context, krdVar);
            ux1 d = ux1.d(context, this.d, this.c, krdVar, i8, i7);
            vx1Var.b = d;
            vx1Var.addView(d, tzg.e(i2, i2, 80));
            d.setIconPadding(an.M(2.0f));
            m6h.b(vx1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            vx1Var.setPivotX(an.M(f));
            vx1Var.setPivotY(an.M(f + 8.0f));
            vx1Var.setVisibility(8);
            vx1Var.setContentDescription(this.a[i]);
            vx1Var.setOnClickListener(new lb(this, i, (byte) 2));
            vx1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    ro1 ro1Var;
                    boolean z3;
                    String M0;
                    u71 u71Var = u22.this.n;
                    if (u71Var != null) {
                        rx1 rx1Var = ((bo1) u71Var).b;
                        byte b = i;
                        if (b == 2) {
                            ro1Var = new ro1(rx1Var, (byte) 2);
                            z3 = true;
                        } else if (b == 3) {
                            ro1Var = new ro1(rx1Var, (byte) 3);
                            z3 = false;
                        } else if (b == 4) {
                            ro1Var = new ro1(rx1Var, (byte) 4);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = rx1Var.getParentActivity();
                        yw5 parentLayout = rx1Var.getParentLayout();
                        ew1 ew1Var = rx1Var.q1;
                        krd resourceProvider = rx1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(an.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(an.M(200.0f));
                        if (!z3) {
                            M0 = qo6.M0(2131745936, null);
                        } else if (z3) {
                            M0 = qo6.M0(2131745938, null);
                        } else {
                            M0 = qo6.M0(2131745937, null);
                        }
                        c8Var.k(M0, 2131232371, null);
                        c8Var.setOnClickListener(new jr3(ro1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        ipe.b(view, ew1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + an.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (an.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(ew1Var, 51, (int) width, (int) measuredHeight);
                        rx1Var.p9 = o8Var;
                        rx1Var.E6(rx1Var.C1, false);
                        rx1Var.p9.setOnDismissListener(new z6(rx1Var, (byte) 2));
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
                ux1 ux1Var = vx1Var.b;
                ux1Var.h = -1.0f;
                ux1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                vx1Var.d = true;
                u23 u23Var = vx1Var.c;
                if (u23Var != null) {
                    u23Var.setReverse(true);
                }
            }
            addView(vx1Var, tzg.e(i2, i2 + 8, this.r));
            ta7VarArr[i] = new ta7(vx1Var, bp0Var, bp0Var2, false, (byte) 21);
            t22 t22Var = this.f[i];
            if (t22Var != null) {
                vx1Var.a(t22Var.a, false);
                bp0Var.a(false, false);
                if (t22Var.a <= 0) {
                    z3 = false;
                }
                bp0Var2.a(z3, false);
                vx1Var.c(t22Var.b, false);
                vx1Var.b(t22Var.c, false);
            }
            a();
        }
        ((bp0) ta7VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(t71 t71Var) {
        this.h = t71Var;
    }

    public void setOnLongClickListener(u71 u71Var) {
        this.n = u71Var;
    }

    @Override
    public final void e0(float f, int i) {
    }
}
