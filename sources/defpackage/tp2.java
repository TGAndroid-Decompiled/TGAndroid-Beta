package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class tp2 extends sz0 {
    public jmc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public tp2(android.content.Context r18, org.telegram.tgnet.TLRPC.Chat r19, long r20, defpackage.cqc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, cqc):void");
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, false, new ka2(this, (byte) 7), this.H0);
        this.O1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.S1) {
            i = 2131751938;
        } else {
            i = 2131751933;
        }
        return wi6.M0(i, null);
    }

    public final void U0(cqc cqcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            k0c k0cVar = this.H0;
            String M0 = wi6.M0(2131751926, null);
            if (this.R1) {
                i = 2131751929;
            } else {
                i = 2131751928;
            }
            dk.M(context, k0cVar, M0, wi6.M0(i, null), wi6.M0(2131754479, null), new vh7(this, cqcVar, z, (byte) 15)).show();
            return;
        }
        cqcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            bi9 bi9Var = this.j1;
            View b1 = bi9Var.b1(this.T1 + 1);
            if (b1 instanceof id9) {
                ((id9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = bi9Var.b1(this.T1 + 2);
            if (b12 instanceof id9) {
                ((id9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
