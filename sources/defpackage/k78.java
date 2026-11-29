package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k78 extends ob6 {
    public final lfb i0;
    public final x88 j0;

    public k78(x88 x88Var, Context context, lfb lfbVar, afb afbVar, View view, FrameLayout frameLayout, lfb lfbVar2) {
        super(context, lfbVar, afbVar, view, frameLayout);
        this.j0 = x88Var;
        this.i0 = lfbVar2;
    }

    @Override
    public final void g(long j) {
        ix7 ix7Var = this.j0.O1;
        if (ix7Var != null) {
            ArrayList arrayList = ix7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((hx7) arrayList.get(i)).a == j) {
                    ((hx7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        wb6 wb6Var = this.i0.B0;
        if (wb6Var != null) {
            return wb6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        ix7 ix7Var = this.j0.O1;
        if (ix7Var == null) {
            return;
        }
        int i3 = ix7Var.a;
        ArrayList arrayList = ix7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new hx7(ix7Var, ix7Var, i3, j, i2, z));
        ix7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        x88 x88Var = this.j0;
        x88Var.P1.setCount((int) getStarsCount());
        jx7 jx7Var = x88Var.P1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        jx7Var.setFilled(z);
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
            fv fvVar = this.c;
            fvVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = fvVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new ah4(this, (byte) 21));
                this.f0.addListener(new kg4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(r53.h);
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
                fvVar.setAlpha(f2);
            }
            invalidate();
        }
        jo2 jo2Var = this.j0.N1;
        if (jo2Var != null) {
            jo2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.C0.setVisibility(i);
    }
}
