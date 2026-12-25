package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class as2 extends j11 {
    public jtc R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public as2(android.content.Context r18, org.telegram.tgnet.TLRPC.Chat r19, long r20, defpackage.cxc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, cxc):void");
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, false, new nc2(this, (byte) 7), this.K0);
        this.R1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.V1) {
            i = 2131751905;
        } else {
            i = 2131751900;
        }
        return uo6.M0(i, null);
    }

    public final void U0(cxc cxcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            z6c z6cVar = this.K0;
            String M0 = uo6.M0(2131751893, null);
            if (this.U1) {
                i = 2131751896;
            } else {
                i = 2131751895;
            }
            el.M(context, z6cVar, M0, uo6.M0(i, null), uo6.M0(2131754479, null), new jn7(this, cxcVar, z, (byte) 16)).show();
            return;
        }
        cxcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            un9 un9Var = this.m1;
            View b1 = un9Var.b1(this.W1 + 1);
            if (b1 instanceof bj9) {
                ((bj9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = un9Var.b1(this.W1 + 2);
            if (b12 instanceof bj9) {
                ((bj9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
