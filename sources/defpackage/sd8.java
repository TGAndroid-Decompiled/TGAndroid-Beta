package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sd8 extends hg6 {
    public final nmb i0;
    public final ef8 j0;

    public sd8(ef8 ef8Var, Context context, nmb nmbVar, cmb cmbVar, View view, FrameLayout frameLayout, nmb nmbVar2) {
        super(context, nmbVar, cmbVar, view, frameLayout);
        this.j0 = ef8Var;
        this.i0 = nmbVar2;
    }

    @Override
    public final void g(long j) {
        n38 n38Var = this.j0.z1;
        if (n38Var != null) {
            ArrayList arrayList = n38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((m38) arrayList.get(i)).a == j) {
                    ((m38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        pg6 pg6Var = this.i0.B0;
        if (pg6Var != null) {
            return pg6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        n38 n38Var = this.j0.z1;
        if (n38Var == null) {
            return;
        }
        int i3 = n38Var.a;
        ArrayList arrayList = n38Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new m38(n38Var, n38Var, i3, j, i2, z));
        n38Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        ef8 ef8Var = this.j0;
        ef8Var.A1.setCount((int) getStarsCount());
        o38 o38Var = ef8Var.A1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        o38Var.setFilled(z);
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
                ofFloat.addUpdateListener(new md4(this, (byte) 29));
                this.f0.addListener(new fj4((byte) 11, this, z));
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
