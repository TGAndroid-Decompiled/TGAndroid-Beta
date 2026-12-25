package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class ui1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public ui1(Object obj, View view, Object obj2, byte b) {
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
                yi1 yi1Var = ((vi1) obj2).n;
                int measuredHeight = yi1Var.w.getMeasuredHeight();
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
                View view2 = ((vo9) obj).a;
                if (view2 instanceof dg2) {
                    ((dg2) view).T3(i2, measuredHeight2 - i2, (yi1Var.b0.getHeightWithKeyboard() - cn.M(48.0f)) - yi1Var.w.getTop(), 0.0f, (view.getY() + yi1.E0(yi1Var).getMeasuredHeight()) - yi1Var.b0.getBackgroundTranslationY(), yi1Var.b0.getMeasuredWidth(), yi1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof do1) && yi1.F0(yi1Var) != null && yi1Var.b0 != null) {
                    ((do1) view).f0((view.getY() + yi1.G0(yi1Var).getMeasuredHeight()) - yi1Var.b0.getBackgroundTranslationY(), yi1Var.b0.getBackgroundSizeY());
                }
                return true;
            default:
                final y42 y42Var = (y42) obj2;
                y42Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                m42 m42Var = (m42) view;
                if (y42Var.L1 == m42Var) {
                    tt0 tt0Var = (tt0) obj;
                    s72 s72Var = y42Var.l2;
                    AnimatorSet animatorSet = y42Var.s2;
                    if (animatorSet != null) {
                        y42Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = m42Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (hd9.f(13.0f, y42Var.p0(), currentItemTop) <= m42Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = s72Var.f;
                    }
                    final float f2 = s72Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    h8b h8bVar = new h8b(new rt4(0.0f));
                    h8bVar.b(new kz3() {
                        @Override
                        public final void a(h8b h8bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            y42 y42Var2 = y42.this;
                            e42 e42Var = y42Var2.m1;
                            m42 m42Var2 = y42Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            e42Var.getClass();
                            e42Var.a(m42Var2, valueOf);
                            y42Var2.l2.b(cn.V1(f2, f, f5));
                            y42Var2.q1(y42Var2.K1, 0);
                            y42Var2.q1(y42Var2.L1, 0);
                        }
                    });
                    h8bVar.a(new w41(y42Var, tt0Var, (byte) 1));
                    i8b i8bVar = new i8b(500.0f);
                    h8bVar.m = i8bVar;
                    i8bVar.a(1.0f);
                    h8bVar.m.b(1000.0f);
                    h8bVar.h();
                    y42Var.C2 = h8bVar;
                }
                return true;
        }
    }
}
