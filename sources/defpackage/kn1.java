package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class kn1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final ov7 e;

    public kn1(gw1 gw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = gw1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        byte b = this.a;
        int i = 2131751873;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        ov7 ov7Var = this.e;
        switch (b) {
            case 0:
                ((gw1) ov7Var).Z8(j, z2, z);
                return;
            case 1:
                iq2 iq2Var = (iq2) ov7Var;
                String M0 = ii6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                dk.s0(iq2Var, M0, ii6.M0(i, null), ii6.M0(2131745963, null), true, new cq2(iq2Var, j, (byte) 0));
                return;
            case 2:
                ir2 ir2Var = (ir2) ov7Var;
                Context context = ir2Var.getContext();
                ayb aybVar = ir2Var.H0;
                String M02 = ii6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                de M = dk.M(context, aybVar, M02, ii6.M0(i, null), ii6.M0(2131745963, null), new hu(ir2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
                    return;
                }
                return;
            default:
                mj7 mj7Var = (mj7) ov7Var;
                if (z2) {
                    arrayList = mj7Var.o0;
                } else {
                    arrayList = mj7Var.n0;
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

    public kn1(ov7 ov7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = ov7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
