package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ap2 extends mz0 {
    public ahc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public ap2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.fkc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, fkc):void");
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, false, new ba2(this, (byte) 7), this.H0);
        this.O1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return ag6.M0(i, null);
    }

    public final void T0(fkc fkcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            hvb hvbVar = this.H0;
            String M0 = ag6.M0(2131751927, null);
            if (this.R1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            rj.M(context, hvbVar, M0, ag6.M0(i, null), ag6.M0(2131754479, null), new re7(this, fkcVar, z, (byte) 15)).show();
            return;
        }
        fkcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            td9 td9Var = this.j1;
            View Y0 = td9Var.Y0(this.T1 + 1);
            if (Y0 instanceof a99) {
                ((a99) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = td9Var.Y0(this.T1 + 2);
            if (Y02 instanceof a99) {
                ((a99) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
