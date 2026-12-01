package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class mo2 extends zy0 {
    public oec O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    public mo2(android.content.Context r17, org.telegram.tgnet.TLRPC.Chat r18, long r19, defpackage.shc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo2.<init>(android.content.Context, org.telegram.tgnet.TLRPC$Chat, long, shc):void");
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, false, new o92(this, (byte) 7), this.H0);
        this.O1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.S1) {
            i = 2131751939;
        } else {
            i = 2131751934;
        }
        return ve6.M0(i, null);
    }

    public final void T0(shc shcVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.S1) {
            Context context = getContext();
            ysb ysbVar = this.H0;
            String M0 = ve6.M0(2131751927, null);
            if (this.R1) {
                i = 2131751930;
            } else {
                i = 2131751929;
            }
            ij.M(context, ysbVar, M0, ve6.M0(i, null), ve6.M0(2131754479, null), new kd7(this, shcVar, z, (byte) 15)).show();
            return;
        }
        shcVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            tb9 tb9Var = this.j1;
            View Y0 = tb9Var.Y0(this.T1 + 1);
            if (Y0 instanceof x69) {
                ((x69) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = tb9Var.Y0(this.T1 + 2);
            if (Y02 instanceof x69) {
                ((x69) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
