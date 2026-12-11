package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class ln1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final nu7 e;

    public ln1(hw1 hw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = hw1Var;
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
        nu7 nu7Var = this.e;
        switch (b) {
            case 0:
                ((hw1) nu7Var).d9(j, z2, z);
                return;
            case 1:
                wp2 wp2Var = (wp2) nu7Var;
                String M0 = jh6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                ck.s0(wp2Var, M0, jh6.M0(i, null), jh6.M0(2131745979, null), true, new qp2(wp2Var, j, (byte) 0));
                return;
            case 2:
                wq2 wq2Var = (wq2) nu7Var;
                Context context = wq2Var.getContext();
                ewb ewbVar = wq2Var.H0;
                String M02 = jh6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                ce M = ck.M(context, ewbVar, M02, jh6.M0(i, null), jh6.M0(2131745979, null), new gu(wq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                    return;
                }
                return;
            default:
                li7 li7Var = (li7) nu7Var;
                if (z2) {
                    arrayList = li7Var.o0;
                } else {
                    arrayList = li7Var.n0;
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

    public ln1(nu7 nu7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = nu7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
