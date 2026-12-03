package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aa8 extends od6 {
    public final gib i0;
    public final nb8 j0;

    public aa8(nb8 nb8Var, Context context, gib gibVar, vhb vhbVar, View view, FrameLayout frameLayout, gib gibVar2) {
        super(context, gibVar, vhbVar, view, frameLayout);
        this.j0 = nb8Var;
        this.i0 = gibVar2;
    }

    @Override
    public final void g(long j) {
        yz7 yz7Var = this.j0.S1;
        if (yz7Var != null) {
            ArrayList arrayList = yz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((xz7) arrayList.get(i)).a == j) {
                    ((xz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        wd6 wd6Var = this.i0.B0;
        if (wd6Var != null) {
            return wd6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        yz7 yz7Var = this.j0.S1;
        if (yz7Var == null) {
            return;
        }
        int i3 = yz7Var.a;
        ArrayList arrayList = yz7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new xz7(yz7Var, yz7Var, i3, j, i2, z));
        yz7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        nb8 nb8Var = this.j0;
        nb8Var.T1.setCount((int) getStarsCount());
        zz7 zz7Var = nb8Var.T1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        zz7Var.setFilled(z);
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
            ru ruVar = this.c;
            ruVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = ruVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new xh4(this, (byte) 23));
                this.f0.addListener(new zh4((byte) 11, this, z));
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
                ruVar.setAlpha(f2);
            }
            invalidate();
        }
        so2 so2Var = this.j0.R1;
        if (so2Var != null) {
            so2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.G0.setVisibility(i);
    }
}
