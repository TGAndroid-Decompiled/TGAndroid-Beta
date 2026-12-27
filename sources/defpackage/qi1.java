package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class qi1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public qi1(Object obj, View view, Object obj2, byte b) {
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
                ui1 ui1Var = ((ri1) obj2).n;
                int measuredHeight = ui1Var.w.getMeasuredHeight();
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
                View view2 = ((pp9) obj).a;
                if (view2 instanceof wf2) {
                    ((wf2) view).U3(i2, measuredHeight2 - i2, (ui1Var.b0.getHeightWithKeyboard() - an.M(48.0f)) - ui1Var.w.getTop(), 0.0f, (view.getY() + ui1.E0(ui1Var).getMeasuredHeight()) - ui1Var.b0.getBackgroundTranslationY(), ui1Var.b0.getMeasuredWidth(), ui1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof zn1) && ui1.F0(ui1Var) != null && ui1Var.b0 != null) {
                    ((zn1) view).g0((view.getY() + ui1.G0(ui1Var).getMeasuredHeight()) - ui1Var.b0.getBackgroundTranslationY(), ui1Var.b0.getBackgroundSizeY());
                }
                return true;
            default:
                final t42 t42Var = (t42) obj2;
                t42Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                h42 h42Var = (h42) view;
                if (t42Var.L1 == h42Var) {
                    pt0 pt0Var = (pt0) obj;
                    n72 n72Var = t42Var.l2;
                    AnimatorSet animatorSet = t42Var.s2;
                    if (animatorSet != null) {
                        t42Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = h42Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (de9.f(13.0f, t42Var.q0(), currentItemTop) <= h42Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = n72Var.f;
                    }
                    final float f2 = n72Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    z8b z8bVar = new z8b(new mt4(0.0f));
                    z8bVar.b(new gz3() {
                        @Override
                        public final void a(z8b z8bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            t42 t42Var2 = t42.this;
                            z32 z32Var = t42Var2.m1;
                            h42 h42Var2 = t42Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            z32Var.getClass();
                            z32Var.a(h42Var2, valueOf);
                            t42Var2.l2.b(an.V1(f2, f, f5));
                            t42Var2.q1(t42Var2.K1, 0);
                            t42Var2.q1(t42Var2.L1, 0);
                        }
                    });
                    z8bVar.a(new s41(t42Var, pt0Var, (byte) 1));
                    a9b a9bVar = new a9b(500.0f);
                    z8bVar.m = a9bVar;
                    a9bVar.a(1.0f);
                    z8bVar.m.b(1000.0f);
                    z8bVar.h();
                    t42Var.C2 = z8bVar;
                }
                return true;
        }
    }
}
