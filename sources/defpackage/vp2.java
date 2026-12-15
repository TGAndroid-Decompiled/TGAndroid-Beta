package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class vp2 extends wz0 {
    public vjc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public vp2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.cnc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, cnc):void");
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, false, new la2(this, (byte) 7), this.H0);
        this.O1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751941;
        } else {
            i = 2131751936;
        }
        return ki6.M0(i, null);
    }

    public final void T0(cnc cncVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            cyb cybVar = this.H0;
            String M0 = ki6.M0(2131751929, null);
            if (this.R1) {
                i = 2131751932;
            } else {
                i = 2131751931;
            }
            dk.M(context, cybVar, M0, ki6.M0(i, null), ki6.M0(2131754479, null), new sg7(this, cncVar, z, (byte) 15)).show();
            return;
        }
        cncVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            gg9 gg9Var = this.j1;
            View a1 = gg9Var.a1(this.T1 + 1);
            if (a1 instanceof mb9) {
                ((mb9) a1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View a12 = gg9Var.a1(this.T1 + 2);
            if (a12 instanceof mb9) {
                ((mb9) a12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
