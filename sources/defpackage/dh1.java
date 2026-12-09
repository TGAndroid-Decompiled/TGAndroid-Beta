package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class dh1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public dh1(Object obj, View view, Object obj2, byte b) {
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
                hh1 hh1Var = ((eh1) obj2).n;
                int measuredHeight = hh1Var.w.getMeasuredHeight();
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
                View view2 = ((ig9) obj).a;
                if (view2 instanceof vd2) {
                    ((vd2) view).B3(i2, measuredHeight2 - i2, (hh1Var.Y.getHeightWithKeyboard() - bm.M(48.0f)) - hh1Var.w.getTop(), 0.0f, (view.getY() + hh1.w0(hh1Var).getMeasuredHeight()) - hh1Var.Y.getBackgroundTranslationY(), hh1Var.Y.getMeasuredWidth(), hh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof pm1) && hh1.x0(hh1Var) != null && hh1Var.Y != null) {
                    ((pm1) view).i0((view.getY() + hh1.y0(hh1Var).getMeasuredHeight()) - hh1Var.Y.getBackgroundTranslationY(), hh1Var.Y.getBackgroundSizeY());
                }
                return true;
            default:
                final f32 f32Var = (f32) obj2;
                f32Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                t22 t22Var = (t22) view;
                if (f32Var.I1 == t22Var) {
                    ds0 ds0Var = (ds0) obj;
                    z52 z52Var = f32Var.i2;
                    AnimatorSet animatorSet = f32Var.p2;
                    if (animatorSet != null) {
                        f32Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = t22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (op9.f(13.0f, f32Var.q0(), currentItemTop) <= t22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = z52Var.f;
                    }
                    final float f2 = z52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fya fyaVar = new fya(new fo4(0.0f));
                    fyaVar.b(new cv3() {
                        @Override
                        public final void a(fya fyaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            f32 f32Var2 = f32.this;
                            l22 l22Var = f32Var2.j1;
                            t22 t22Var2 = f32Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            l22Var.getClass();
                            l22Var.a(t22Var2, valueOf);
                            f32Var2.i2.b(bm.U1(f2, f, f5));
                            f32Var2.q1(f32Var2.H1, 0);
                            f32Var2.q1(f32Var2.I1, 0);
                        }
                    });
                    fyaVar.a(new g31(f32Var, ds0Var, (byte) 1));
                    gya gyaVar = new gya(500.0f);
                    fyaVar.m = gyaVar;
                    gyaVar.a(1.0f);
                    fyaVar.m.b(1000.0f);
                    fyaVar.h();
                    f32Var.z2 = fyaVar;
                }
                return true;
        }
    }
}
