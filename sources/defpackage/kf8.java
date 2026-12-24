package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kf8 extends wg6 {
    public final qob i0;
    public final vg8 j0;

    public kf8(vg8 vg8Var, Context context, qob qobVar, fob fobVar, View view, FrameLayout frameLayout, qob qobVar2) {
        super(context, qobVar, fobVar, view, frameLayout);
        this.j0 = vg8Var;
        this.i0 = qobVar2;
    }

    @Override
    public final void g(long j) {
        f58 f58Var = this.j0.z1;
        if (f58Var != null) {
            ArrayList arrayList = f58Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((e58) arrayList.get(i)).a == j) {
                    ((e58) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        eh6 eh6Var = this.i0.B0;
        if (eh6Var != null) {
            return eh6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        f58 f58Var = this.j0.z1;
        if (f58Var == null) {
            return;
        }
        int i3 = f58Var.a;
        ArrayList arrayList = f58Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new e58(f58Var, f58Var, i3, j, i2, z));
        f58Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        vg8 vg8Var = this.j0;
        vg8Var.A1.setCount((int) getStarsCount());
        g58 g58Var = vg8Var.A1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        g58Var.setFilled(z);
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
                this.f0.addListener(new xk4((byte) 10, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(a73.h);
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
        mp2 mp2Var = this.j0.y1;
        if (mp2Var != null) {
            mp2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.n0.setVisibility(i);
    }
}
