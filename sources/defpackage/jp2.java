package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class jp2 extends wz0 {
    public rhc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public jp2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.xkc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, xkc):void");
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, false, new ia2(this, (byte) 7), this.H0);
        this.O1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751941;
        } else {
            i = 2131751936;
        }
        return jh6.M0(i, null);
    }

    public final void T0(xkc xkcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            ewb ewbVar = this.H0;
            String M0 = jh6.M0(2131751929, null);
            if (this.R1) {
                i = 2131751932;
            } else {
                i = 2131751931;
            }
            ck.M(context, ewbVar, M0, jh6.M0(i, null), jh6.M0(2131754479, null), new pf7(this, xkcVar, z, (byte) 15)).show();
            return;
        }
        xkcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            ye9 ye9Var = this.j1;
            View Z0 = ye9Var.Z0(this.T1 + 1);
            if (Z0 instanceof fa9) {
                ((fa9) Z0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Z02 = ye9Var.Z0(this.T1 + 2);
            if (Z02 instanceof fa9) {
                ((fa9) Z02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
