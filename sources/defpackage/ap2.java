package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ap2 extends mz0 {
    public lfc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public ap2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.qic r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, qic):void");
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, false, new ca2(this, (byte) 7), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return qf6.M0(i, null);
    }

    public final void T0(qic qicVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            stb stbVar = this.H0;
            String M0 = qf6.M0(2131751927, null);
            if (this.R1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            rj.M(context, stbVar, M0, qf6.M0(i, null), qf6.M0(2131754479, null), new ie7(this, qicVar, z, (byte) 15)).show();
            return;
        }
        qicVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            mc9 mc9Var = this.j1;
            View Y0 = mc9Var.Y0(this.T1 + 1);
            if (Y0 instanceof r79) {
                ((r79) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = mc9Var.Y0(this.T1 + 2);
            if (Y02 instanceof r79) {
                ((r79) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
