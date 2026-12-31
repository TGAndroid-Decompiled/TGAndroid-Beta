package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ra8 extends ad6 {
    public final efb l0;
    public final xb8 m0;

    public ra8(xb8 xb8Var, Context context, efb efbVar, ueb uebVar, View view, FrameLayout frameLayout, efb efbVar2) {
        super(context, efbVar, uebVar, view, frameLayout);
        this.m0 = xb8Var;
        this.l0 = efbVar2;
    }

    @Override
    public final void g(long j) {
        e18 e18Var = this.m0.C1;
        if (e18Var != null) {
            ArrayList arrayList = e18Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((d18) arrayList.get(i)).a == j) {
                    ((d18) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final bnc getDefaultSendAs() {
        id6 id6Var = this.l0.E0;
        if (id6Var != null) {
            return id6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        e18 e18Var = this.m0.C1;
        if (e18Var == null) {
            return;
        }
        int i3 = e18Var.a;
        ArrayList arrayList = e18Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new d18(e18Var, e18Var, i3, j, i2, z));
        e18Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        xb8 xb8Var = this.m0;
        xb8Var.D1.setCount((int) getStarsCount());
        f18 f18Var = xb8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        f18Var.setFilled(z);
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
            pv pvVar = this.c;
            pvVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = pvVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new c76(this, (byte) 2));
                this.i0.addListener(new ij4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(t43.h);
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
                pvVar.setAlpha(f2);
            }
            invalidate();
        }
        ln2 ln2Var = this.m0.B1;
        if (ln2Var != null) {
            ln2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
