package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mk8 extends ol6 {
    public final kub l0;
    public final xl8 m0;

    public mk8(xl8 xl8Var, Context context, kub kubVar, ztb ztbVar, View view, FrameLayout frameLayout, kub kubVar2) {
        super(context, kubVar, ztbVar, view, frameLayout);
        this.m0 = xl8Var;
        this.l0 = kubVar2;
    }

    @Override
    public final void g(long j) {
        da8 da8Var = this.m0.C1;
        if (da8Var != null) {
            ArrayList arrayList = da8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ca8) arrayList.get(i)).a == j) {
                    ((ca8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        wl6 wl6Var = this.l0.E0;
        if (wl6Var != null) {
            return wl6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        da8 da8Var = this.m0.C1;
        if (da8Var == null) {
            return;
        }
        int i3 = da8Var.a;
        ArrayList arrayList = da8Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new ca8(da8Var, da8Var, i3, j, i2, z));
        da8Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        xl8 xl8Var = this.m0;
        xl8Var.D1.setCount((int) getStarsCount());
        ea8 ea8Var = xl8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        ea8Var.setFilled(z);
    }

    @Override
    public final void p(boolean z, boolean z2) {
        float f;
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            ev evVar = this.c;
            evVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = evVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new yk6(this, (byte) 0));
                this.i0.addListener(new ro4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(i83.h);
                this.i0.start();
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
                evVar.setAlpha(f2);
            }
            invalidate();
        }
        sq2 sq2Var = this.m0.B1;
        if (sq2Var != null) {
            sq2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
