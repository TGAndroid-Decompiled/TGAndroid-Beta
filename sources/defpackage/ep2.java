package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ep2 extends rz0 {
    public hhc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public ep2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.mkc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, mkc):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, false, new ga2(this, (byte) 7), this.H0);
        this.O1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751940;
        } else {
            i = 2131751935;
        }
        return fg6.M0(i, null);
    }

    public final void T0(mkc mkcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            nvb nvbVar = this.H0;
            String M0 = fg6.M0(2131751928, null);
            if (this.R1) {
                i = 2131751931;
            } else {
                i = 2131751930;
            }
            xj.M(context, nvbVar, M0, fg6.M0(i, null), fg6.M0(2131754479, null), new we7(this, mkcVar, z, (byte) 15)).show();
            return;
        }
        mkcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            ce9 ce9Var = this.j1;
            View Z0 = ce9Var.Z0(this.T1 + 1);
            if (Z0 instanceof j99) {
                ((j99) Z0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Z02 = ce9Var.Z0(this.T1 + 2);
            if (Z02 instanceof j99) {
                ((j99) Z02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
