package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class bh1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public bh1(Object obj, View view, Object obj2, byte b) {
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
                fh1 fh1Var = ((ch1) obj2).n;
                int measuredHeight = fh1Var.w.getMeasuredHeight();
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
                View view2 = ((cj9) obj).a;
                if (view2 instanceof yd2) {
                    ((yd2) view).S3(i2, measuredHeight2 - i2, (fh1Var.Y.getHeightWithKeyboard() - bm.M(48.0f)) - fh1Var.w.getTop(), 0.0f, (view.getY() + fh1.x0(fh1Var).getMeasuredHeight()) - fh1Var.Y.getBackgroundTranslationY(), fh1Var.Y.getMeasuredWidth(), fh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof im1) && fh1.y0(fh1Var) != null && fh1Var.Y != null) {
                    ((im1) view).g0((view.getY() + fh1.z0(fh1Var).getMeasuredHeight()) - fh1Var.Y.getBackgroundTranslationY(), fh1Var.Y.getBackgroundSizeY());
                }
                return true;
            default:
                final u22 u22Var = (u22) obj2;
                u22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                i22 i22Var = (i22) view;
                if (u22Var.I1 == i22Var) {
                    cs0 cs0Var = (cs0) obj;
                    p52 p52Var = u22Var.i2;
                    AnimatorSet animatorSet = u22Var.p2;
                    if (animatorSet != null) {
                        u22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = i22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (nu9.f(13.0f, u22Var.q0(), currentItemTop) <= i22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = p52Var.f;
                    }
                    final float f2 = p52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    l1b l1bVar = new l1b(new to4(0.0f));
                    l1bVar.b(new sv3() {
                        @Override
                        public final void a(l1b l1bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            u22 u22Var2 = u22.this;
                            a22 a22Var = u22Var2.j1;
                            i22 i22Var2 = u22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            a22Var.getClass();
                            a22Var.a(i22Var2, valueOf);
                            u22Var2.i2.b(bm.V1(f2, f, f5));
                            u22Var2.q1(u22Var2.H1, 0);
                            u22Var2.q1(u22Var2.I1, 0);
                        }
                    });
                    l1bVar.a(new d31(u22Var, cs0Var, (byte) 1));
                    m1b m1bVar = new m1b(500.0f);
                    l1bVar.m = m1bVar;
                    m1bVar.a(1.0f);
                    l1bVar.m.b(1000.0f);
                    l1bVar.h();
                    u22Var.z2 = l1bVar;
                }
                return true;
        }
    }
}
