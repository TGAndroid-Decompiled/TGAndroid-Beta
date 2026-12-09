package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class jp2 extends wz0 {
    public bic O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public jp2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.glc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, glc):void");
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, false, new ka2(this, (byte) 7), this.H0);
        this.O1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751940;
        } else {
            i = 2131751935;
        }
        return kh6.M0(i, null);
    }

    public final void T0(glc glcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            iwb iwbVar = this.H0;
            String M0 = kh6.M0(2131751928, null);
            if (this.R1) {
                i = 2131751931;
            } else {
                i = 2131751930;
            }
            dk.M(context, iwbVar, M0, kh6.M0(i, null), kh6.M0(2131754479, null), new bg7(this, glcVar, z, (byte) 15)).show();
            return;
        }
        glcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            hf9 hf9Var = this.j1;
            View Z0 = hf9Var.Z0(this.T1 + 1);
            if (Z0 instanceof oa9) {
                ((oa9) Z0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Z02 = hf9Var.Z0(this.T1 + 2);
            if (Z02 instanceof oa9) {
                ((oa9) Z02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
