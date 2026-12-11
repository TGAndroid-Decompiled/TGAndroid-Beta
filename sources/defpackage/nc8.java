package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nc8 extends jf6 {
    public final ukb i0;
    public final zd8 j0;

    public nc8(zd8 zd8Var, Context context, ukb ukbVar, jkb jkbVar, View view, FrameLayout frameLayout, ukb ukbVar2) {
        super(context, ukbVar, jkbVar, view, frameLayout);
        this.j0 = zd8Var;
        this.i0 = ukbVar2;
    }

    @Override
    public final void g(long j) {
        h28 h28Var = this.j0.y1;
        if (h28Var != null) {
            ArrayList arrayList = h28Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((g28) arrayList.get(i)).a == j) {
                    ((g28) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        rf6 rf6Var = this.i0.B0;
        if (rf6Var != null) {
            return rf6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        h28 h28Var = this.j0.y1;
        if (h28Var == null) {
            return;
        }
        int i3 = h28Var.a;
        ArrayList arrayList = h28Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new g28(h28Var, h28Var, i3, j, i2, z));
        h28Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        zd8 zd8Var = this.j0;
        zd8Var.z1.setCount((int) getStarsCount());
        i28 i28Var = zd8Var.z1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        i28Var.setFilled(z);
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
            bv bvVar = this.c;
            bvVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = bvVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new wc4(this, (byte) 29));
                this.f0.addListener(new ri4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(r63.h);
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
                bvVar.setAlpha(f2);
            }
            invalidate();
        }
        cp2 cp2Var = this.j0.x1;
        if (cp2Var != null) {
            cp2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.m0.setVisibility(i);
    }
}
