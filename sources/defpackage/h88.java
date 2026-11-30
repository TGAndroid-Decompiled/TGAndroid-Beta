package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h88 extends xb6 {
    public final jgb i0;
    public final t98 j0;

    public h88(t98 t98Var, Context context, jgb jgbVar, yfb yfbVar, View view, FrameLayout frameLayout, jgb jgbVar2) {
        super(context, jgbVar, yfbVar, view, frameLayout);
        this.j0 = t98Var;
        this.i0 = jgbVar2;
    }

    @Override
    public final void g(long j) {
        ey7 ey7Var = this.j0.O1;
        if (ey7Var != null) {
            ArrayList arrayList = ey7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((dy7) arrayList.get(i)).a == j) {
                    ((dy7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        fc6 fc6Var = this.i0.B0;
        if (fc6Var != null) {
            return fc6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        ey7 ey7Var = this.j0.O1;
        if (ey7Var == null) {
            return;
        }
        int i3 = ey7Var.a;
        ArrayList arrayList = ey7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new dy7(ey7Var, ey7Var, i3, j, i2, z));
        ey7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        t98 t98Var = this.j0;
        t98Var.P1.setCount((int) getStarsCount());
        fy7 fy7Var = t98Var.P1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        fy7Var.setFilled(z);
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
            fu fuVar = this.c;
            fuVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = fuVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new gi4(this, (byte) 20));
                this.f0.addListener(new jg4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(v43.h);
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
                fuVar.setAlpha(f2);
            }
            invalidate();
        }
        nn2 nn2Var = this.j0.N1;
        if (nn2Var != null) {
            nn2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.C0.setVisibility(i);
    }
}
