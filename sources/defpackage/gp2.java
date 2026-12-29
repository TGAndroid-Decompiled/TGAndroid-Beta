package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class gp2 extends d01 {
    public f8f R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public gp2(android.content.Context r18, defpackage.bxb r19, long r20, defpackage.ubf r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp2.<init>(android.content.Context, bxb, long, ubf):void");
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, false, new ga2(this, (byte) 7), this.K0);
        this.R1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.V1) {
            i = 2131751905;
        } else {
            i = 2131751900;
        }
        return fj6.M0(i, null);
    }

    public final void U0(ubf ubfVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            ule uleVar = this.K0;
            String M0 = fj6.M0(2131751893, null);
            if (this.U1) {
                i = 2131751896;
            } else {
                i = 2131751895;
            }
            qk.M(context, uleVar, M0, fj6.M0(i, null), fj6.M0(2131754479, null), new lh7(this, ubfVar, z, (byte) 16)).show();
            return;
        }
        ubfVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            ch9 ch9Var = this.m1;
            View b1 = ch9Var.b1(this.W1 + 1);
            if (b1 instanceof oc9) {
                ((oc9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = ch9Var.b1(this.W1 + 2);
            if (b12 instanceof oc9) {
                ((oc9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
