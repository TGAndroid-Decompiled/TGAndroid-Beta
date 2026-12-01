package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k98 extends vc6 {
    public final nhb i0;
    public final xa8 j0;

    public k98(xa8 xa8Var, Context context, nhb nhbVar, chb chbVar, View view, FrameLayout frameLayout, nhb nhbVar2) {
        super(context, nhbVar, chbVar, view, frameLayout);
        this.j0 = xa8Var;
        this.i0 = nhbVar2;
    }

    @Override
    public final void g(long j) {
        iz7 iz7Var = this.j0.O1;
        if (iz7Var != null) {
            ArrayList arrayList = iz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((hz7) arrayList.get(i)).a == j) {
                    ((hz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        dd6 dd6Var = this.i0.B0;
        if (dd6Var != null) {
            return dd6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        iz7 iz7Var = this.j0.O1;
        if (iz7Var == null) {
            return;
        }
        int i3 = iz7Var.a;
        ArrayList arrayList = iz7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new hz7(iz7Var, iz7Var, i3, j, i2, z));
        iz7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        xa8 xa8Var = this.j0;
        xa8Var.P1.setCount((int) getStarsCount());
        jz7 jz7Var = xa8Var.P1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        jz7Var.setFilled(z);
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
            eu euVar = this.c;
            euVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = euVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new dh4(this, (byte) 23));
                this.f0.addListener(new fh4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(q53.h);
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
                euVar.setAlpha(f2);
            }
            invalidate();
        }
        fo2 fo2Var = this.j0.N1;
        if (fo2Var != null) {
            fo2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.C0.setVisibility(i);
    }
}
