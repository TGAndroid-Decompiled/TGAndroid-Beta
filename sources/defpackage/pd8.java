package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pd8 extends fg6 {
    public final gmb i0;
    public final bf8 j0;

    public pd8(bf8 bf8Var, Context context, gmb gmbVar, vlb vlbVar, View view, FrameLayout frameLayout, gmb gmbVar2) {
        super(context, gmbVar, vlbVar, view, frameLayout);
        this.j0 = bf8Var;
        this.i0 = gmbVar2;
    }

    @Override
    public final void g(long j) {
        j38 j38Var = this.j0.z1;
        if (j38Var != null) {
            ArrayList arrayList = j38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((i38) arrayList.get(i)).a == j) {
                    ((i38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        ng6 ng6Var = this.i0.B0;
        if (ng6Var != null) {
            return ng6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        j38 j38Var = this.j0.z1;
        if (j38Var == null) {
            return;
        }
        int i3 = j38Var.a;
        ArrayList arrayList = j38Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new i38(j38Var, j38Var, i3, j, i2, z));
        j38Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        bf8 bf8Var = this.j0;
        bf8Var.A1.setCount((int) getStarsCount());
        k38 k38Var = bf8Var.A1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        k38Var.setFilled(z);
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
            cv cvVar = this.c;
            cvVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = cvVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new kd4(this, (byte) 29));
                this.f0.addListener(new dj4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(f73.h);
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
                cvVar.setAlpha(f2);
            }
            invalidate();
        }
        op2 op2Var = this.j0.y1;
        if (op2Var != null) {
            op2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.n0.setVisibility(i);
    }
}
