package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ur2 extends e11 {
    public wde R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public ur2(android.content.Context r18, org.telegram.tgnet.TLRPC.Chat r19, long r20, defpackage.qhe r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, qhe):void");
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, false, new hc2(this, (byte) 7), this.K0);
        this.R1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.V1) {
            i = 2131751905;
        } else {
            i = 2131751900;
        }
        return qo6.M0(i, null);
    }

    public final void U0(qhe qheVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            krd krdVar = this.K0;
            String M0 = qo6.M0(2131751893, null);
            if (this.U1) {
                i = 2131751896;
            } else {
                i = 2131751895;
            }
            dl.M(context, krdVar, M0, qo6.M0(i, null), qo6.M0(2131754479, null), new pn7(this, qheVar, z, (byte) 16)).show();
            return;
        }
        qheVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            oo9 oo9Var = this.m1;
            View b1 = oo9Var.b1(this.W1 + 1);
            if (b1 instanceof wj9) {
                ((wj9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = oo9Var.b1(this.W1 + 2);
            if (b12 instanceof wj9) {
                ((wj9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
