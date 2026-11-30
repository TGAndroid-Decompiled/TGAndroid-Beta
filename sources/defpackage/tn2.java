package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class tn2 extends oy0 {
    public ccc S1;
    public boolean T1;
    public final FrameLayout U1;
    public final boolean V1;
    public final boolean W1;
    public int X1;

    public tn2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.gfc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, gfc):void");
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, false, new t82(this, (byte) 7), this.J0);
        this.S1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.W1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return sc6.M0(i, null);
    }

    public final void Z0(gfc gfcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.W1) {
            Context context = getContext();
            kqb kqbVar = this.J0;
            String M0 = sc6.M0(2131751927, null);
            if (this.V1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            ij.M(context, kqbVar, M0, sc6.M0(i, null), sc6.M0(2131754479, null), new hb7(this, gfcVar, z, (byte) 15)).show();
            return;
        }
        gfcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void a1(boolean z) {
        boolean z2;
        if (this.T1 != z) {
            this.T1 = z;
            l99 l99Var = this.n1;
            View X0 = l99Var.X0(this.X1 + 1);
            if (X0 instanceof p49) {
                ((p49) X0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View X02 = l99Var.X0(this.X1 + 2);
            if (X02 instanceof p49) {
                ((p49) X02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.S1.O(true);
            }
        }
    }
}
