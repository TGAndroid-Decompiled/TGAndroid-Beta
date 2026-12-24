package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class cs2 extends k11 {
    public suc R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public cs2(android.content.Context r18, org.telegram.tgnet.TLRPC.Chat r19, long r20, defpackage.kyc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, kyc):void");
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, false, new pc2(this, (byte) 7), this.K0);
        this.R1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.V1) {
            i = 2131751905;
        } else {
            i = 2131751900;
        }
        return xo6.M0(i, null);
    }

    public final void U0(kyc kycVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            h8c h8cVar = this.K0;
            String M0 = xo6.M0(2131751893, null);
            if (this.U1) {
                i = 2131751896;
            } else {
                i = 2131751895;
            }
            el.M(context, h8cVar, M0, xo6.M0(i, null), xo6.M0(2131754479, null), new xn7(this, kycVar, z, (byte) 16)).show();
            return;
        }
        kycVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            uo9 uo9Var = this.m1;
            View b1 = uo9Var.b1(this.W1 + 1);
            if (b1 instanceof bk9) {
                ((bk9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = uo9Var.b1(this.W1 + 2);
            if (b12 instanceof bk9) {
                ((bk9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
