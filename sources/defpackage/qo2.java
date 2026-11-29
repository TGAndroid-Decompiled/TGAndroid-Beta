package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class qo2 extends nz0 {
    public ncc S1;
    public boolean T1;
    public final FrameLayout U1;
    public final boolean V1;
    public final boolean W1;
    public int X1;

    public qo2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.rfc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, rfc):void");
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, false, new q92(this, (byte) 7), this.J0);
        this.S1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.W1) {
            i = 2131751915;
        } else {
            i = 2131751910;
        }
        return nd6.M0(i, null);
    }

    public final void Z0(rfc rfcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.W1) {
            Context context = getContext();
            wqb wqbVar = this.J0;
            String M0 = nd6.M0(2131751903, null);
            if (this.V1) {
                i = 2131751906;
            } else {
                i = 2131751905;
            }
            jk.M(context, wqbVar, M0, nd6.M0(i, null), nd6.M0(2131754479, null), new ec7(this, rfcVar, z, (byte) 15)).show();
            return;
        }
        rfcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void a1(boolean z) {
        boolean z2;
        if (this.T1 != z) {
            this.T1 = z;
            u99 u99Var = this.n1;
            View W0 = u99Var.W0(this.X1 + 1);
            if (W0 instanceof w49) {
                ((w49) W0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View W02 = u99Var.W0(this.X1 + 2);
            if (W02 instanceof w49) {
                ((w49) W02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.S1.O(true);
            }
        }
    }
}
