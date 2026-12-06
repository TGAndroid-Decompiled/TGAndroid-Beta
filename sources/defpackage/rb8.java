package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rb8 extends fe6 {
    public final dkb i0;
    public final dd8 j0;

    public rb8(dd8 dd8Var, Context context, dkb dkbVar, sjb sjbVar, View view, FrameLayout frameLayout, dkb dkbVar2) {
        super(context, dkbVar, sjbVar, view, frameLayout);
        this.j0 = dd8Var;
        this.i0 = dkbVar2;
    }

    @Override
    public final void g(long j) {
        n18 n18Var = this.j0.y1;
        if (n18Var != null) {
            ArrayList arrayList = n18Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((m18) arrayList.get(i)).a == j) {
                    ((m18) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        ne6 ne6Var = this.i0.B0;
        if (ne6Var != null) {
            return ne6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        n18 n18Var = this.j0.y1;
        if (n18Var == null) {
            return;
        }
        int i3 = n18Var.a;
        ArrayList arrayList = n18Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new m18(n18Var, n18Var, i3, j, i2, z));
        n18Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        dd8 dd8Var = this.j0;
        dd8Var.z1.setCount((int) getStarsCount());
        o18 o18Var = dd8Var.z1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        o18Var.setFilled(z);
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
            xu xuVar = this.c;
            xuVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = xuVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new dc4(this, (byte) 27));
                this.f0.addListener(new oi4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(n63.h);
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
                xuVar.setAlpha(f2);
            }
            invalidate();
        }
        xo2 xo2Var = this.j0.x1;
        if (xo2Var != null) {
            xo2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.m0.setVisibility(i);
    }
}
