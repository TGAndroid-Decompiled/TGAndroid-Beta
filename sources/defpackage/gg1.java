package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class gg1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public gg1(Object obj, View view, Object obj2, byte b) {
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
                kg1 kg1Var = ((hg1) obj2).n;
                int measuredHeight = kg1Var.w.getMeasuredHeight();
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
                View view2 = ((zc9) obj).a;
                if (view2 instanceof yc2) {
                    ((yc2) view).D3(i2, measuredHeight2 - i2, (kg1Var.Y.getHeightWithKeyboard() - gl.M(48.0f)) - kg1Var.w.getTop(), 0.0f, (view.getY() + kg1.w0(kg1Var).getMeasuredHeight()) - kg1Var.Y.getBackgroundTranslationY(), kg1Var.Y.getMeasuredWidth(), kg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof rl1) && kg1.x0(kg1Var) != null && kg1Var.Y != null) {
                    ((rl1) view).j0((view.getY() + kg1.y0(kg1Var).getMeasuredHeight()) - kg1Var.Y.getBackgroundTranslationY(), kg1Var.Y.getBackgroundSizeY());
                }
                return true;
            default:
                final j22 j22Var = (j22) obj2;
                j22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                x12 x12Var = (x12) view;
                if (j22Var.I1 == x12Var) {
                    gr0 gr0Var = (gr0) obj;
                    d52 d52Var = j22Var.i2;
                    AnimatorSet animatorSet = j22Var.p2;
                    if (animatorSet != null) {
                        j22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = x12Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (nm9.f(13.0f, j22Var.q0(), currentItemTop) <= x12Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = d52Var.f;
                    }
                    final float f2 = d52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    uua uuaVar = new uua(new vm4(0.0f));
                    uuaVar.b(new yt3() {
                        @Override
                        public final void a(uua uuaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            j22 j22Var2 = j22.this;
                            p12 p12Var = j22Var2.j1;
                            x12 x12Var2 = j22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            p12Var.getClass();
                            p12Var.a(x12Var2, valueOf);
                            j22Var2.i2.b(gl.S1(f2, f, f5));
                            j22Var2.q1(j22Var2.H1, 0);
                            j22Var2.q1(j22Var2.I1, 0);
                        }
                    });
                    uuaVar.a(new j21(j22Var, gr0Var, (byte) 1));
                    vua vuaVar = new vua(500.0f);
                    uuaVar.m = vuaVar;
                    vuaVar.a(1.0f);
                    uuaVar.m.b(1000.0f);
                    uuaVar.h();
                    j22Var.z2 = uuaVar;
                }
                return true;
        }
    }
}
