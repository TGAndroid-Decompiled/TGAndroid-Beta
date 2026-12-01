package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class mo2 extends zy0 {
    public qec O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public mo2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.vhc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, vhc):void");
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, false, new o92(this, (byte) 7), this.H0);
        this.O1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return ue6.M0(i, null);
    }

    public final void T0(vhc vhcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            atb atbVar = this.H0;
            String M0 = ue6.M0(2131751927, null);
            if (this.R1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            ij.M(context, atbVar, M0, ue6.M0(i, null), ue6.M0(2131754479, null), new kd7(this, vhcVar, z, (byte) 15)).show();
            return;
        }
        vhcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            ub9 ub9Var = this.j1;
            View Y0 = ub9Var.Y0(this.T1 + 1);
            if (Y0 instanceof z69) {
                ((z69) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = ub9Var.Y0(this.T1 + 2);
            if (Y02 instanceof z69) {
                ((z69) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
