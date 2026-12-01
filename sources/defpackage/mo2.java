package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class mo2 extends zy0 {
    public lec O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public mo2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.phc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, phc):void");
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(this.j1, getContext(), this.a, 0, false, new o92(this, (byte) 7), this.H0);
        this.O1 = lecVar;
        lecVar.r = false;
        return lecVar;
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

    public final void T0(phc phcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            vsb vsbVar = this.H0;
            String M0 = ue6.M0(2131751927, null);
            if (this.R1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            ij.M(context, vsbVar, M0, ue6.M0(i, null), ue6.M0(2131754479, null), new kd7(this, phcVar, z, (byte) 15)).show();
            return;
        }
        phcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            qb9 qb9Var = this.j1;
            View Y0 = qb9Var.Y0(this.T1 + 1);
            if (Y0 instanceof u69) {
                ((u69) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = qb9Var.Y0(this.T1 + 2);
            if (Y02 instanceof u69) {
                ((u69) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
