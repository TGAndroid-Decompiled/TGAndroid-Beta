package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class tg1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public tg1(Object obj, View view, Object obj2, byte b) {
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
                xg1 xg1Var = ((ug1) obj2).n;
                int measuredHeight = xg1Var.w.getMeasuredHeight();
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
                View view2 = ((ue9) obj).a;
                if (view2 instanceof ld2) {
                    ((ld2) view).E3(i2, measuredHeight2 - i2, (xg1Var.Y.getHeightWithKeyboard() - pl.M(48.0f)) - xg1Var.w.getTop(), 0.0f, (view.getY() + xg1.w0(xg1Var).getMeasuredHeight()) - xg1Var.Y.getBackgroundTranslationY(), xg1Var.Y.getMeasuredWidth(), xg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof em1) && xg1.x0(xg1Var) != null && xg1Var.Y != null) {
                    ((em1) view).j0((view.getY() + xg1.y0(xg1Var).getMeasuredHeight()) - xg1Var.Y.getBackgroundTranslationY(), xg1Var.Y.getBackgroundSizeY());
                }
                return true;
            default:
                final w22 w22Var = (w22) obj2;
                w22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                k22 k22Var = (k22) view;
                if (w22Var.I1 == k22Var) {
                    tr0 tr0Var = (tr0) obj;
                    q52 q52Var = w22Var.i2;
                    AnimatorSet animatorSet = w22Var.p2;
                    if (animatorSet != null) {
                        w22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = k22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (io9.f(13.0f, w22Var.q0(), currentItemTop) <= k22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = q52Var.f;
                    }
                    final float f2 = q52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    axa axaVar = new axa(new zn4(0.0f));
                    axaVar.b(new uu3() {
                        @Override
                        public final void a(axa axaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            w22 w22Var2 = w22.this;
                            c22 c22Var = w22Var2.j1;
                            k22 k22Var2 = w22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            c22Var.getClass();
                            c22Var.a(k22Var2, valueOf);
                            w22Var2.i2.b(pl.T1(f2, f, f5));
                            w22Var2.q1(w22Var2.H1, 0);
                            w22Var2.q1(w22Var2.I1, 0);
                        }
                    });
                    axaVar.a(new w21(w22Var, tr0Var, (byte) 1));
                    bxa bxaVar = new bxa(500.0f);
                    axaVar.m = bxaVar;
                    bxaVar.a(1.0f);
                    axaVar.m.b(1000.0f);
                    axaVar.h();
                    w22Var.z2 = axaVar;
                }
                return true;
        }
    }
}
