package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class if8 extends og6 {
    public final lmb l0;
    public final tg8 m0;

    public if8(tg8 tg8Var, Context context, lmb lmbVar, amb ambVar, View view, FrameLayout frameLayout, lmb lmbVar2) {
        super(context, lmbVar, ambVar, view, frameLayout);
        this.m0 = tg8Var;
        this.l0 = lmbVar2;
    }

    @Override
    public final void g(long j) {
        o58 o58Var = this.m0.C1;
        if (o58Var != null) {
            ArrayList arrayList = o58Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((n58) arrayList.get(i)).a == j) {
                    ((n58) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final ukc getDefaultSendAs() {
        wg6 wg6Var = this.l0.E0;
        if (wg6Var != null) {
            return wg6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        o58 o58Var = this.m0.C1;
        if (o58Var == null) {
            return;
        }
        int i3 = o58Var.a;
        ArrayList arrayList = o58Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new n58(o58Var, o58Var, i3, j, i2, z));
        o58Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        tg8 tg8Var = this.m0;
        tg8Var.D1.setCount((int) getStarsCount());
        p58 p58Var = tg8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        p58Var.setFilled(z);
    }

    @Override
    public final void p(boolean z, boolean z2) {
        float f;
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            ov ovVar = this.c;
            ovVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = ovVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new na6(this, (byte) 2));
                this.i0.addListener(new wl4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(i63.h);
                this.i0.start();
            } else {
                if (z) {
                    f = 0.0f;
                } else {
                    f = 0.5f;
                }
                this.a.setAlpha(f);
                if (z) {
                    f2 = 0.0f;
                }
                ovVar.setAlpha(f2);
            }
            invalidate();
        }
        zo2 zo2Var = this.m0.B1;
        if (zo2Var != null) {
            zo2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
