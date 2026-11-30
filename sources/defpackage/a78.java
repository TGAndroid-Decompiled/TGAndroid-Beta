package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a78 extends sa6 {
    public final cfb i0;
    public final m88 j0;

    public a78(m88 m88Var, Context context, cfb cfbVar, reb rebVar, View view, FrameLayout frameLayout, cfb cfbVar2) {
        super(context, cfbVar, rebVar, view, frameLayout);
        this.j0 = m88Var;
        this.i0 = cfbVar2;
    }

    @Override
    public final void g(long j) {
        xw7 xw7Var = this.j0.I1;
        if (xw7Var != null) {
            ArrayList arrayList = xw7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ww7) arrayList.get(i)).a == j) {
                    ((ww7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        ab6 ab6Var = this.i0.B0;
        if (ab6Var != null) {
            return ab6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        xw7 xw7Var = this.j0.I1;
        if (xw7Var == null) {
            return;
        }
        int i3 = xw7Var.a;
        ArrayList arrayList = xw7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new ww7(xw7Var, xw7Var, i3, j, i2, z));
        xw7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        m88 m88Var = this.j0;
        m88Var.J1.setCount((int) getStarsCount());
        yw7 yw7Var = m88Var.J1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        yw7Var.setFilled(z);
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
                ofFloat.addUpdateListener(new zh4(this, (byte) 20));
                this.f0.addListener(new dg4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(t43.h);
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
        mn2 mn2Var = this.j0.H1;
        if (mn2Var != null) {
            mn2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.w0.setVisibility(i);
    }
}
