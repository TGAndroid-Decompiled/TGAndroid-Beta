package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class un2 extends oy0 {
    public jdc S1;
    public boolean T1;
    public final FrameLayout U1;
    public final boolean V1;
    public final boolean W1;
    public int X1;

    public un2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.ngc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, ngc):void");
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, false, new u82(this, (byte) 7), this.J0);
        this.S1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.W1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return xd6.M0(i, null);
    }

    public final void Z0(ngc ngcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.W1) {
            Context context = getContext();
            trb trbVar = this.J0;
            String M0 = xd6.M0(2131751927, null);
            if (this.V1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            jj.M(context, trbVar, M0, xd6.M0(i, null), xd6.M0(2131754479, null), new jc7(this, ngcVar, z, (byte) 15)).show();
            return;
        }
        ngcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void a1(boolean z) {
        boolean z2;
        if (this.T1 != z) {
            this.T1 = z;
            ra9 ra9Var = this.n1;
            View X0 = ra9Var.X0(this.X1 + 1);
            if (X0 instanceof v59) {
                ((v59) X0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View X02 = ra9Var.X0(this.X1 + 2);
            if (X02 instanceof v59) {
                ((v59) X02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.S1.O(true);
            }
        }
    }
}
