package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class dn1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final nt7 e;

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
        nt7 nt7Var = this.e;
        switch (b) {
            case 0:
                ((bw1) nt7Var).c9(j, z2, z);
                return;
            case 1:
                op2 op2Var = (op2) nt7Var;
                String M0 = ag6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                rj.s0(op2Var, M0, ag6.M0(i, null), ag6.M0(2131745995, null), true, new ip2(op2Var, j, (byte) 0));
                return;
            case 2:
                oq2 oq2Var = (oq2) nt7Var;
                Context context = oq2Var.getContext();
                hvb hvbVar = oq2Var.H0;
                String M02 = ag6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                qd M = rj.M(context, hvbVar, M02, ag6.M0(i, null), ag6.M0(2131745995, null), new wt(oq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                    return;
                }
                return;
            default:
                kh7 kh7Var = (kh7) nt7Var;
                if (z2) {
                    arrayList = kh7Var.o0;
                } else {
                    arrayList = kh7Var.n0;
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

    public dn1(nt7 nt7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = nt7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
