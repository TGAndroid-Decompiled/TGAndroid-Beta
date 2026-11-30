package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class em1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final hq7 e;

    public em1(cv1 cv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = cv1Var;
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
        hq7 hq7Var = this.e;
        switch (b) {
            case 0:
                ((cv1) hq7Var).b9(j, z2, z);
                return;
            case 1:
                ho2 ho2Var = (ho2) hq7Var;
                String M0 = xd6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                jj.s0(ho2Var, M0, xd6.M0(i, null), xd6.M0(2131746040, null), true, new bo2(ho2Var, j, (byte) 0));
                return;
            case 2:
                hp2 hp2Var = (hp2) hq7Var;
                Context context = hp2Var.getContext();
                trb trbVar = hp2Var.J0;
                String M02 = xd6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                id M = jj.M(context, trbVar, M02, xd6.M0(i, null), xd6.M0(2131746040, null), new jt(hp2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                    return;
                }
                return;
            default:
                ef7 ef7Var = (ef7) hq7Var;
                if (z2) {
                    arrayList = ef7Var.m0;
                } else {
                    arrayList = ef7Var.l0;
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

    public em1(hq7 hq7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = hq7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
