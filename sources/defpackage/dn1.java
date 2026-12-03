package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class dn1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final zr7 e;

    public dn1(bw1 bw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = bw1Var;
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
        zr7 zr7Var = this.e;
        switch (b) {
            case 0:
                ((bw1) zr7Var).c9(j, z2, z);
                return;
            case 1:
                np2 np2Var = (np2) zr7Var;
                String M0 = of6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                qj.s0(np2Var, M0, of6.M0(i, null), of6.M0(2131746035, null), true, new hp2(np2Var, j, (byte) 0));
                return;
            case 2:
                nq2 nq2Var = (nq2) zr7Var;
                Context context = nq2Var.getContext();
                rtb rtbVar = nq2Var.H0;
                String M02 = of6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                pd M = qj.M(context, rtbVar, M02, of6.M0(i, null), of6.M0(2131746035, null), new vt(nq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    return;
                }
                return;
            default:
                yg7 yg7Var = (yg7) zr7Var;
                if (z2) {
                    arrayList = yg7Var.m0;
                } else {
                    arrayList = yg7Var.l0;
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

    public dn1(zr7 zr7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = zr7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
