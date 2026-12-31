package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
public final class sg1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public sg1(Object obj, View view, Object obj2, byte b) {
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
                vg1 vg1Var = ((tg1) obj2).n;
                int measuredHeight = vg1Var.w.getMeasuredHeight();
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
                View view2 = ((rc9) obj).a;
                if (view2 instanceof hc2) {
                    ((hc2) view).X3(i2, measuredHeight2 - i2, (vg1Var.b0.getHeightWithKeyboard() - pm.M(48.0f)) - vg1Var.w.getTop(), 0.0f, (view.getY() + vg1.D0(vg1Var).getMeasuredHeight()) - vg1Var.b0.getBackgroundTranslationY(), vg1Var.b0.getMeasuredWidth(), vg1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if ((view2 instanceof wl1) && vg1.E0(vg1Var) != null && vg1Var.b0 != null) {
                    ((wl1) view).f0((view.getY() + vg1.F0(vg1Var).getMeasuredHeight()) - vg1Var.b0.getBackgroundTranslationY(), vg1Var.b0.getBackgroundSizeY());
                }
                return true;
            default:
                final s12 s12Var = (s12) obj2;
                s12Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                g12 g12Var = (g12) view;
                if (s12Var.L1 == g12Var) {
                    is0 is0Var = (is0) obj;
                    k42 k42Var = s12Var.l2;
                    AnimatorSet animatorSet = s12Var.s2;
                    if (animatorSet != null) {
                        s12Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = g12Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (dd8.e(13.0f, s12Var.p0(), currentItemTop) <= g12Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = k42Var.f;
                    }
                    final float f2 = k42Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ata ataVar = new ata(new dn4(0.0f));
                    ataVar.b(new qu3() {
                        @Override
                        public final void a(ata ataVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            s12 s12Var2 = s12.this;
                            a12 a12Var = s12Var2.m1;
                            g12 g12Var2 = s12Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            a12Var.getClass();
                            a12Var.a(g12Var2, valueOf);
                            s12Var2.l2.b(pm.V1(f2, f, f5));
                            s12Var2.q1(s12Var2.K1, 0);
                            s12Var2.q1(s12Var2.L1, 0);
                        }
                    });
                    ataVar.a(new f31(s12Var, is0Var, (byte) 1));
                    bta btaVar = new bta(500.0f);
                    ataVar.m = btaVar;
                    btaVar.a(1.0f);
                    ataVar.m.b(1000.0f);
                    ataVar.h();
                    s12Var.C2 = ataVar;
                }
                return true;
        }
    }
}
