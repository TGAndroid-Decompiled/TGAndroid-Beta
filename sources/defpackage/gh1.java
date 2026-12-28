package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class gh1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public gh1(Object obj, View view, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = view;
        this.c = obj2;
    }

    @Override
    public final boolean onPreDraw() {
        final float f;
        byte b = this.a;
        int i = 0;
        boolean z = false;
        Object obj = this.c;
        View view = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                jh1 jh1Var = ((hh1) obj2).n;
                int measuredHeight = jh1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                if (top < 0) {
                    i = -top;
                }
                int i2 = i;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i2 + measuredHeight;
                }
                View view2 = ((kg9) obj).a;
                if (view2 instanceof od2) {
                    ((od2) view).U3(i2, measuredHeight2 - i2, (jh1Var.b0.getHeightWithKeyboard() - nm.M(48.0f)) - jh1Var.w.getTop(), 0.0f, (view.getY() + jh1.E0(jh1Var).getMeasuredHeight()) - jh1Var.b0.getBackgroundTranslationY(), jh1Var.b0.getMeasuredWidth(), jh1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof om1) && jh1.F0(jh1Var) != null && jh1Var.b0 != null) {
                    ((om1) view).h0((view.getY() + jh1.G0(jh1Var).getMeasuredHeight()) - jh1Var.b0.getBackgroundTranslationY(), jh1Var.b0.getBackgroundSizeY());
                }
                return true;
            default:
                final v22 v22Var = (v22) obj2;
                v22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                j22 j22Var = (j22) view;
                if (v22Var.L1 == j22Var) {
                    rs0 rs0Var = (rs0) obj;
                    n52 n52Var = v22Var.l2;
                    AnimatorSet animatorSet = v22Var.s2;
                    if (animatorSet != null) {
                        v22Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = j22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (g59.f(13.0f, v22Var.q0(), currentItemTop) <= j22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = n52Var.f;
                    }
                    final float f2 = n52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    xxa xxaVar = new xxa(new op4(0.0f));
                    xxaVar.b(new fw3() {
                        @Override
                        public final void a(xxa xxaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            v22 v22Var2 = v22.this;
                            d22 d22Var = v22Var2.m1;
                            j22 j22Var2 = v22Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            d22Var.getClass();
                            d22Var.a(j22Var2, valueOf);
                            v22Var2.l2.b(nm.V1(f2, f, f5));
                            v22Var2.q1(v22Var2.K1, 0);
                            v22Var2.q1(v22Var2.L1, 0);
                        }
                    });
                    xxaVar.a(new q31(v22Var, rs0Var, (byte) 1));
                    yxa yxaVar = new yxa(500.0f);
                    xxaVar.m = yxaVar;
                    yxaVar.a(1.0f);
                    xxaVar.m.b(1000.0f);
                    xxaVar.h();
                    v22Var.C2 = xxaVar;
                }
                return true;
        }
    }
}
