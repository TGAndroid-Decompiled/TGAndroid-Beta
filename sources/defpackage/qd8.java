package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class qd8 extends kg6 {
    public final qkb l0;
    public final bf8 m0;

    public qd8(bf8 bf8Var, Context context, qkb qkbVar, fkb fkbVar, View view, FrameLayout frameLayout, qkb qkbVar2) {
        super(context, qkbVar, fkbVar, view, frameLayout);
        this.m0 = bf8Var;
        this.l0 = qkbVar2;
    }

    @Override
    public final void g(long j) {
        v38 v38Var = this.m0.C1;
        if (v38Var != null) {
            ArrayList arrayList = v38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((u38) arrayList.get(i)).a == j) {
                    ((u38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final cic getDefaultSendAs() {
        sg6 sg6Var = this.l0.E0;
        if (sg6Var != null) {
            return sg6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        v38 v38Var = this.m0.C1;
        if (v38Var == null) {
            return;
        }
        int i3 = v38Var.a;
        ArrayList arrayList = v38Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new u38(v38Var, v38Var, i3, j, i2, z));
        v38Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        bf8 bf8Var = this.m0;
        bf8Var.D1.setCount((int) getStarsCount());
        w38 w38Var = bf8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        w38Var.setFilled(z);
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
            ov ovVar = this.c;
            ovVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = ovVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new ja6(this, (byte) 2));
                this.i0.addListener(new vl4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(h63.h);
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
                ovVar.setAlpha(f2);
            }
            invalidate();
        }
        yo2 yo2Var = this.m0.B1;
        if (yo2Var != null) {
            yo2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
