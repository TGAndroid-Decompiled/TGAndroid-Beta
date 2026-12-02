package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ba8 extends pd6 {
    public final hib i0;
    public final ob8 j0;

    public ba8(ob8 ob8Var, Context context, hib hibVar, whb whbVar, View view, FrameLayout frameLayout, hib hibVar2) {
        super(context, hibVar, whbVar, view, frameLayout);
        this.j0 = ob8Var;
        this.i0 = hibVar2;
    }

    @Override
    public final void g(long j) {
        zz7 zz7Var = this.j0.S1;
        if (zz7Var != null) {
            ArrayList arrayList = zz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((yz7) arrayList.get(i)).a == j) {
                    ((yz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        xd6 xd6Var = this.i0.B0;
        if (xd6Var != null) {
            return xd6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        zz7 zz7Var = this.j0.S1;
        if (zz7Var == null) {
            return;
        }
        int i3 = zz7Var.a;
        ArrayList arrayList = zz7Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new yz7(zz7Var, zz7Var, i3, j, i2, z));
        zz7Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        ob8 ob8Var = this.j0;
        ob8Var.T1.setCount((int) getStarsCount());
        a08 a08Var = ob8Var.T1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        a08Var.setFilled(z);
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
                ofFloat.addUpdateListener(new yh4(this, (byte) 23));
                this.f0.addListener(new ai4((byte) 11, this, z));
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
