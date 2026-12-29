package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class hh1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public hh1(Object obj, View view, Object obj2, byte b) {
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
                kh1 kh1Var = ((ih1) obj2).n;
                int measuredHeight = kh1Var.w.getMeasuredHeight();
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
                View view2 = ((ci9) obj).a;
                if (view2 instanceof pd2) {
                    ((pd2) view).X3(i2, measuredHeight2 - i2, (kh1Var.b0.getHeightWithKeyboard() - nm.M(48.0f)) - kh1Var.w.getTop(), 0.0f, (view.getY() + kh1.E0(kh1Var).getMeasuredHeight()) - kh1Var.b0.getBackgroundTranslationY(), kh1Var.b0.getMeasuredWidth(), kh1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof pm1) && kh1.F0(kh1Var) != null && kh1Var.b0 != null) {
                    ((pm1) view).h0((view.getY() + kh1.G0(kh1Var).getMeasuredHeight()) - kh1Var.b0.getBackgroundTranslationY(), kh1Var.b0.getBackgroundSizeY());
                }
                return true;
            default:
                final w22 w22Var = (w22) obj2;
                w22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                k22 k22Var = (k22) view;
                if (w22Var.L1 == k22Var) {
                    rs0 rs0Var = (rs0) obj;
                    o52 o52Var = w22Var.l2;
                    AnimatorSet animatorSet = w22Var.s2;
                    if (animatorSet != null) {
                        w22Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = k22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (y69.f(13.0f, w22Var.q0(), currentItemTop) <= k22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = o52Var.f;
                    }
                    final float f2 = o52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    sza szaVar = new sza(new pp4(0.0f));
                    szaVar.b(new gw3() {
                        @Override
                        public final void a(sza szaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            w22 w22Var2 = w22.this;
                            e22 e22Var = w22Var2.m1;
                            k22 k22Var2 = w22Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            e22Var.getClass();
                            e22Var.a(k22Var2, valueOf);
                            w22Var2.l2.b(nm.V1(f2, f, f5));
                            w22Var2.q1(w22Var2.K1, 0);
                            w22Var2.q1(w22Var2.L1, 0);
                        }
                    });
                    szaVar.a(new r31(w22Var, rs0Var, (byte) 1));
                    tza tzaVar = new tza(500.0f);
                    szaVar.m = tzaVar;
                    tzaVar.a(1.0f);
                    szaVar.m.b(1000.0f);
                    szaVar.h();
                    w22Var.C2 = szaVar;
                }
                return true;
        }
    }
}
