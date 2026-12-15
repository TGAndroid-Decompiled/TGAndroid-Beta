package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vd8 extends kg6 {
    public final smb i0;
    public final hf8 j0;

    public vd8(hf8 hf8Var, Context context, smb smbVar, hmb hmbVar, View view, FrameLayout frameLayout, smb smbVar2) {
        super(context, smbVar, hmbVar, view, frameLayout);
        this.j0 = hf8Var;
        this.i0 = smbVar2;
    }

    @Override
    public final void g(long j) {
        q38 q38Var = this.j0.z1;
        if (q38Var != null) {
            ArrayList arrayList = q38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((p38) arrayList.get(i)).a == j) {
                    ((p38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        sg6 sg6Var = this.i0.B0;
        if (sg6Var != null) {
            return sg6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        q38 q38Var = this.j0.z1;
        if (q38Var == null) {
            return;
        }
        int i3 = q38Var.a;
        ArrayList arrayList = q38Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new p38(q38Var, q38Var, i3, j, i2, z));
        q38Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        hf8 hf8Var = this.j0;
        hf8Var.A1.setCount((int) getStarsCount());
        r38 r38Var = hf8Var.A1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        r38Var.setFilled(z);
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
                ofFloat.addUpdateListener(new nd4(this, (byte) 29));
                this.f0.addListener(new gj4((byte) 11, this, z));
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
