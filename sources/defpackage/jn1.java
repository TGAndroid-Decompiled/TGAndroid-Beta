package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class jn1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final ut7 e;

    public jn1(gw1 gw1Var, long j, boolean z, boolean z2) {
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
        int i = 2131751872;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        ut7 ut7Var = this.e;
        switch (b) {
            case 0:
                ((gw1) ut7Var).c9(j, z2, z);
                return;
            case 1:
                sp2 sp2Var = (sp2) ut7Var;
                String M0 = fg6.M0(2131751873, null);
                if (z2) {
                    i = 2131751875;
                } else if (z) {
                    i = 2131751874;
                }
                xj.s0(sp2Var, M0, fg6.M0(i, null), fg6.M0(2131745996, null), true, new mp2(sp2Var, j, (byte) 0));
                return;
            case 2:
                sq2 sq2Var = (sq2) ut7Var;
                Context context = sq2Var.getContext();
                nvb nvbVar = sq2Var.H0;
                String M02 = fg6.M0(2131751873, null);
                if (z2) {
                    i = 2131751875;
                } else if (z) {
                    i = 2131751874;
                }
                wd M = xj.M(context, nvbVar, M02, fg6.M0(i, null), fg6.M0(2131745996, null), new bu(sq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    return;
                }
                return;
            default:
                qh7 qh7Var = (qh7) ut7Var;
                if (z2) {
                    arrayList = qh7Var.o0;
                } else {
                    arrayList = qh7Var.n0;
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

    public jn1(ut7 ut7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = ut7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
