package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class eh1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public eh1(Object obj, View view, Object obj2, byte b) {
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
                ih1 ih1Var = ((fh1) obj2).n;
                int measuredHeight = ih1Var.w.getMeasuredHeight();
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
                View view2 = ((hh9) obj).a;
                if (view2 instanceof yd2) {
                    ((yd2) view).I3(i2, measuredHeight2 - i2, (ih1Var.Y.getHeightWithKeyboard() - bm.M(48.0f)) - ih1Var.w.getTop(), 0.0f, (view.getY() + ih1.x0(ih1Var).getMeasuredHeight()) - ih1Var.Y.getBackgroundTranslationY(), ih1Var.Y.getMeasuredWidth(), ih1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof lm1) && ih1.y0(ih1Var) != null && ih1Var.Y != null) {
                    ((lm1) view).g0((view.getY() + ih1.z0(ih1Var).getMeasuredHeight()) - ih1Var.Y.getBackgroundTranslationY(), ih1Var.Y.getBackgroundSizeY());
                }
                return true;
            default:
                final b32 b32Var = (b32) obj2;
                b32Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                p22 p22Var = (p22) view;
                if (b32Var.I1 == p22Var) {
                    es0 es0Var = (es0) obj;
                    v52 v52Var = b32Var.i2;
                    AnimatorSet animatorSet = b32Var.p2;
                    if (animatorSet != null) {
                        b32Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = p22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (ss9.f(13.0f, b32Var.q0(), currentItemTop) <= p22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = v52Var.f;
                    }
                    final float f2 = v52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    pza pzaVar = new pza(new vo4(0.0f));
                    pzaVar.b(new rv3() {
                        @Override
                        public final void a(pza pzaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            b32 b32Var2 = b32.this;
                            h22 h22Var = b32Var2.j1;
                            p22 p22Var2 = b32Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            h22Var.getClass();
                            h22Var.a(p22Var2, valueOf);
                            b32Var2.i2.b(bm.U1(f2, f, f5));
                            b32Var2.q1(b32Var2.H1, 0);
                            b32Var2.q1(b32Var2.I1, 0);
                        }
                    });
                    pzaVar.a(new g31(b32Var, es0Var, (byte) 1));
                    qza qzaVar = new qza(500.0f);
                    pzaVar.m = qzaVar;
                    qzaVar.a(1.0f);
                    pzaVar.m.b(1000.0f);
                    pzaVar.h();
                    b32Var.z2 = pzaVar;
                }
                return true;
        }
    }
}
