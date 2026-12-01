package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class qm1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final jr7 e;

    public qm1(ov1 ov1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = ov1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        byte b = this.a;
        int i = 2131751871;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        jr7 jr7Var = this.e;
        switch (b) {
            case 0:
                ((ov1) jr7Var).b9(j, z2, z);
                return;
            case 1:
                ap2 ap2Var = (ap2) jr7Var;
                String M0 = ve6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                ij.s0(ap2Var, M0, ve6.M0(i, null), ve6.M0(2131746040, null), true, new uo2(ap2Var, j, (byte) 0));
                return;
            case 2:
                aq2 aq2Var = (aq2) jr7Var;
                Context context = aq2Var.getContext();
                ysb ysbVar = aq2Var.H0;
                String M02 = ve6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                hd M = ij.M(context, ysbVar, M02, ve6.M0(i, null), ve6.M0(2131746040, null), new ht(aq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
                    return;
                }
                return;
            default:
                fg7 fg7Var = (fg7) jr7Var;
                if (z2) {
                    arrayList = fg7Var.m0;
                } else {
                    arrayList = fg7Var.l0;
                }
                if (z) {
                    if (!arrayList.contains(Long.valueOf(j))) {
                        arrayList.add(Long.valueOf(j));
                        return;
                    }
                    return;
                }
                arrayList.remove(Long.valueOf(j));
                return;
        }
    }

    public qm1(jr7 jr7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = jr7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
