package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class vp2 extends wz0 {
    public rjc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public vp2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.xmc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, xmc):void");
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, false, new la2(this, (byte) 7), this.H0);
        this.O1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751941;
        } else {
            i = 2131751936;
        }
        return hi6.M0(i, null);
    }

    public final void T0(xmc xmcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            yxb yxbVar = this.H0;
            String M0 = hi6.M0(2131751929, null);
            if (this.R1) {
                i = 2131751932;
            } else {
                i = 2131751931;
            }
            dk.M(context, yxbVar, M0, hi6.M0(i, null), hi6.M0(2131754479, null), new pg7(this, xmcVar, z, (byte) 15)).show();
            return;
        }
        xmcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            dg9 dg9Var = this.j1;
            View a1 = dg9Var.a1(this.T1 + 1);
            if (a1 instanceof jb9) {
                ((jb9) a1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View a12 = dg9Var.a1(this.T1 + 2);
            if (a12 instanceof jb9) {
                ((jb9) a12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
