package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tl8 extends qm6 {
    public final ewb l0;
    public final fn8 m0;

    public tl8(fn8 fn8Var, Context context, ewb ewbVar, tvb tvbVar, View view, FrameLayout frameLayout, ewb ewbVar2) {
        super(context, ewbVar, tvbVar, view, frameLayout);
        this.m0 = fn8Var;
        this.l0 = ewbVar2;
    }

    @Override
    public final void g(long j) {
        ob8 ob8Var = this.m0.C1;
        if (ob8Var != null) {
            ArrayList arrayList = ob8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((nb8) arrayList.get(i)).a == j) {
                    ((nb8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        ym6 ym6Var = this.l0.E0;
        if (ym6Var != null) {
            return ym6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        ob8 ob8Var = this.m0.C1;
        if (ob8Var == null) {
            return;
        }
        int i3 = ob8Var.a;
        ArrayList arrayList = ob8Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new nb8(ob8Var, ob8Var, i3, j, i2, z));
        ob8Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        fn8 fn8Var = this.m0;
        fn8Var.D1.setCount((int) getStarsCount());
        pb8 pb8Var = fn8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        pb8Var.setFilled(z);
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
            cw cwVar = this.c;
            cwVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = cwVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new lg6(this, (byte) 2));
                this.i0.addListener(new pp4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(d93.h);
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
                cwVar.setAlpha(f2);
            }
            invalidate();
        }
        nr2 nr2Var = this.m0.B1;
        if (nr2Var != null) {
            nr2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
