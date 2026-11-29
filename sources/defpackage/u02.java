package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class u02 extends FrameLayout implements v94 {
    public static final int[] s = {2131232192, 2131232525, 2131231765, 2131232689, 2131231853, 2131232525, 2131232525};
    public final String[] a;
    public final wqb b;
    public final cm0 c;
    public final lm0 d;
    public final oz6[] e;
    public final t02[] f;
    public w51 h;
    public x51 n;
    public int r;

    public u02(Context context, wqb wqbVar, cm0 cm0Var, lm0 lm0Var) {
        super(context);
        this.a = new String[]{nd6.M0(2131753914, null), nd6.M0(2131754810, null), nd6.M0(2131754837, null), nd6.M0(2131754785, null), nd6.M0(2131754799, null), nd6.M0(2131754773, null), nd6.M0(2131754774, null)};
        this.e = new oz6[7];
        this.f = new t02[7];
        this.r = 83;
        this.d = lm0Var;
        this.c = cm0Var;
        this.b = wqbVar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            oz6[] oz6VarArr = this.e;
            if (i2 < oz6VarArr.length && oz6VarArr[i2] != null) {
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
            oz6[] oz6VarArr = this.e;
            if (i2 < oz6VarArr.length) {
                oz6 oz6Var = oz6VarArr[i2];
                if (oz6Var != null) {
                    cw1 cw1Var = (cw1) oz6Var.b;
                    float f2 = ((fn0) oz6Var.c).e;
                    float f3 = ((fn0) oz6Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    cw1Var.setVisibility(i);
                    cw1Var.setAlpha(f2);
                    cw1Var.setScaleX(hm.R1(0.7f, 1.0f, f2));
                    cw1Var.setScaleY(hm.R1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        cw1Var.setTranslationY(((1.0f - f2) * hm.L(80.0f)) - f);
                    }
                    f += (hm.L((f3 * 10.0f) + 10.0f) + hm.L(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final t02 b(int i) {
        t02[] t02VarArr = this.f;
        if (t02VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            t02VarArr[i] = obj;
        }
        return t02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        oz6 oz6Var = this.e[i];
        if (oz6Var != null) {
            ((cw1) oz6Var.b).a(i2, z);
            fn0 fn0Var = (fn0) oz6Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            fn0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        oz6 oz6Var = this.e[1];
        if (oz6Var != null) {
            ((cw1) oz6Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        oz6[] oz6VarArr = this.e;
        oz6 oz6Var = oz6VarArr[i];
        if (oz6Var == null && !z) {
            return;
        }
        if (oz6Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = r53.h;
                j = 300;
            } else {
                interpolator = vo.a;
                j = 280;
            }
            fn0 fn0Var = new fn0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = r53.h;
                j2 = 300;
            } else {
                interpolator2 = vo.a;
                j2 = 280;
            }
            fn0 fn0Var2 = new fn0(i6, this, interpolator2, j2, false);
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
            wqb wqbVar = this.b;
            cw1 cw1Var = new cw1(context, wqbVar);
            bw1 d = bw1.d(context, this.d, this.c, wqbVar, i8, i7);
            cw1Var.b = d;
            cw1Var.addView(d, dve.e(i2, i2, 80));
            d.setIconPadding(hm.L(2.0f));
            s1f.b(cw1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            cw1Var.setPivotX(hm.L(f));
            cw1Var.setPivotY(hm.L(f + 8.0f));
            cw1Var.setVisibility(8);
            cw1Var.setContentDescription(this.a[i]);
            cw1Var.setOnClickListener(new ib(this, i, (byte) 2));
            cw1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    hn1 hn1Var;
                    boolean z3;
                    String M0;
                    x51 x51Var = u02.this.n;
                    if (x51Var != null) {
                        zv1 zv1Var = ((em1) x51Var).b;
                        byte b = i;
                        if (b == 2) {
                            hn1Var = new hn1(zv1Var, (byte) 0);
                            z3 = true;
                        } else if (b == 3) {
                            hn1Var = new hn1(zv1Var, (byte) 1);
                            z3 = false;
                        } else if (b == 4) {
                            hn1Var = new hn1(zv1Var, (byte) 2);
                            z3 = true;
                        }
                        Activity parentActivity = zv1Var.getParentActivity();
                        qm5 parentLayout = zv1Var.getParentLayout();
                        nu1 nu1Var = zv1Var.m1;
                        wqb resourceProvider = zv1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(hm.L(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(hm.L(200.0f));
                        if (!z3) {
                            M0 = nd6.M0(2131746067, null);
                        } else if (z3) {
                            M0 = nd6.M0(2131746069, null);
                        } else {
                            M0 = nd6.M0(2131746068, null);
                        }
                        a8Var.j(M0, 2131232362, null);
                        a8Var.setOnClickListener(new lm3(hn1Var, (byte) 6));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        amc.b(view, nu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + hm.L(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (hm.O1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(nu1Var, 51, (int) width, (int) measuredHeight);
                        zv1Var.h9 = m8Var;
                        zv1Var.x6(zv1Var.y1, false);
                        zv1Var.h9.setOnDismissListener(new x6(zv1Var, (byte) 2));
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
                bw1 bw1Var = cw1Var.b;
                bw1Var.h = -1.0f;
                bw1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                cw1Var.d = true;
                kz2 kz2Var = cw1Var.c;
                if (kz2Var != null) {
                    kz2Var.setReverse(true);
                }
            }
            addView(cw1Var, dve.e(i2, i2 + 8, this.r));
            oz6VarArr[i] = new oz6(cw1Var, fn0Var, fn0Var2, false, (byte) 18);
            t02 t02Var = this.f[i];
            if (t02Var != null) {
                cw1Var.a(t02Var.a, false);
                fn0Var.a(false, false);
                if (t02Var.a <= 0) {
                    z3 = false;
                }
                fn0Var2.a(z3, false);
                cw1Var.c(t02Var.b, false);
                cw1Var.b(t02Var.c, false);
            }
            a();
        }
        ((fn0) oz6VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(w51 w51Var) {
        this.h = w51Var;
    }

    public void setOnLongClickListener(x51 x51Var) {
        this.n = x51Var;
    }

    @Override
    public final void X(float f, int i) {
    }
}
