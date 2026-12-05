package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kb8 extends ae6 {
    public final ujb i0;
    public final wc8 j0;

    public kb8(wc8 wc8Var, Context context, ujb ujbVar, jjb jjbVar, View view, FrameLayout frameLayout, ujb ujbVar2) {
        super(context, ujbVar, jjbVar, view, frameLayout);
        this.j0 = wc8Var;
        this.i0 = ujbVar2;
    }

    @Override
    public final void g(long j) {
        g18 g18Var = this.j0.S1;
        if (g18Var != null) {
            ArrayList arrayList = g18Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((f18) arrayList.get(i)).a == j) {
                    ((f18) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        ie6 ie6Var = this.i0.B0;
        if (ie6Var != null) {
            return ie6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        g18 g18Var = this.j0.S1;
        if (g18Var == null) {
            return;
        }
        int i3 = g18Var.a;
        ArrayList arrayList = g18Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new f18(g18Var, g18Var, i3, j, i2, z));
        g18Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        wc8 wc8Var = this.j0;
        wc8Var.T1.setCount((int) getStarsCount());
        h18 h18Var = wc8Var.T1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        h18Var.setFilled(z);
    }

    @Override
    public final void p(boolean z, boolean z2) {
        float f;
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            su suVar = this.c;
            suVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = suVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new zb4(this, (byte) 27));
                this.f0.addListener(new ki4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(j63.h);
                this.f0.start();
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
                suVar.setAlpha(f2);
            }
            invalidate();
        }
        to2 to2Var = this.j0.R1;
        if (to2Var != null) {
            to2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.G0.setVisibility(i);
    }
}
