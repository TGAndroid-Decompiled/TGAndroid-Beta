package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h98 extends uc6 {
    public final khb i0;
    public final ua8 j0;

    public h98(ua8 ua8Var, Context context, khb khbVar, zgb zgbVar, View view, FrameLayout frameLayout, khb khbVar2) {
        super(context, khbVar, zgbVar, view, frameLayout);
        this.j0 = ua8Var;
        this.i0 = khbVar2;
    }

    @Override
    public final void g(long j) {
        fz7 fz7Var = this.j0.O1;
        if (fz7Var != null) {
            ArrayList arrayList = fz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ez7) arrayList.get(i)).a == j) {
                    ((ez7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        cd6 cd6Var = this.i0.B0;
        if (cd6Var != null) {
            return cd6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        fz7 fz7Var = this.j0.O1;
        if (fz7Var == null) {
            return;
        }
        int i3 = fz7Var.a;
        ArrayList arrayList = fz7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new ez7(fz7Var, fz7Var, i3, j, i2, z));
        fz7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        ua8 ua8Var = this.j0;
        ua8Var.P1.setCount((int) getStarsCount());
        gz7 gz7Var = ua8Var.P1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        gz7Var.setFilled(z);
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
                ofFloat.addUpdateListener(new ch4(this, (byte) 23));
                this.f0.addListener(new eh4((byte) 11, this, z));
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
