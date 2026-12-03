package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class ug1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public ug1(Object obj, View view, Object obj2, byte b) {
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
                yg1 yg1Var = ((vg1) obj2).n;
                int measuredHeight = yg1Var.w.getMeasuredHeight();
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
                View view2 = ((pd9) obj).a;
                if (view2 instanceof md2) {
                    ((md2) view).E3(i2, measuredHeight2 - i2, (yg1Var.Y.getHeightWithKeyboard() - pl.M(48.0f)) - yg1Var.w.getTop(), 0.0f, (view.getY() + yg1.w0(yg1Var).getMeasuredHeight()) - yg1Var.Y.getBackgroundTranslationY(), yg1Var.Y.getMeasuredWidth(), yg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof fm1) && yg1.x0(yg1Var) != null && yg1Var.Y != null) {
                    ((fm1) view).k0((view.getY() + yg1.y0(yg1Var).getMeasuredHeight()) - yg1Var.Y.getBackgroundTranslationY(), yg1Var.Y.getBackgroundSizeY());
                }
                return true;
            default:
                final x22 x22Var = (x22) obj2;
                x22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                l22 l22Var = (l22) view;
                if (x22Var.I1 == l22Var) {
                    tr0 tr0Var = (tr0) obj;
                    r52 r52Var = x22Var.i2;
                    AnimatorSet animatorSet = x22Var.p2;
                    if (animatorSet != null) {
                        x22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = l22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (ep9.f(13.0f, x22Var.q0(), currentItemTop) <= l22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = r52Var.f;
                    }
                    final float f2 = r52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    nva nvaVar = new nva(new qn4(0.0f));
                    nvaVar.b(new tu3() {
                        @Override
                        public final void a(nva nvaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            x22 x22Var2 = x22.this;
                            d22 d22Var = x22Var2.j1;
                            l22 l22Var2 = x22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            d22Var.getClass();
                            d22Var.a(l22Var2, valueOf);
                            x22Var2.i2.b(pl.T1(f2, f, f5));
                            x22Var2.q1(x22Var2.H1, 0);
                            x22Var2.q1(x22Var2.I1, 0);
                        }
                    });
                    nvaVar.a(new w21(x22Var, tr0Var, (byte) 1));
                    ova ovaVar = new ova(500.0f);
                    nvaVar.m = ovaVar;
                    ovaVar.a(1.0f);
                    nvaVar.m.b(1000.0f);
                    nvaVar.h();
                    x22Var.z2 = nvaVar;
                }
                return true;
        }
    }
}
