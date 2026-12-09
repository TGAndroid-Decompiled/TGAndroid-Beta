package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class on1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final zu7 e;

    public on1(kw1 kw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = kw1Var;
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
        zu7 zu7Var = this.e;
        switch (b) {
            case 0:
                ((kw1) zu7Var).c9(j, z2, z);
                return;
            case 1:
                xp2 xp2Var = (xp2) zu7Var;
                String M0 = kh6.M0(2131751873, null);
                if (z2) {
                    i = 2131751875;
                } else if (z) {
                    i = 2131751874;
                }
                dk.s0(xp2Var, M0, kh6.M0(i, null), kh6.M0(2131745987, null), true, new rp2(xp2Var, j, (byte) 0));
                return;
            case 2:
                xq2 xq2Var = (xq2) zu7Var;
                Context context = xq2Var.getContext();
                iwb iwbVar = xq2Var.H0;
                String M02 = kh6.M0(2131751873, null);
                if (z2) {
                    i = 2131751875;
                } else if (z) {
                    i = 2131751874;
                }
                de M = dk.M(context, iwbVar, M02, kh6.M0(i, null), kh6.M0(2131745987, null), new gu(xq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                    return;
                }
                return;
            default:
                xi7 xi7Var = (xi7) zu7Var;
                if (z2) {
                    arrayList = xi7Var.o0;
                } else {
                    arrayList = xi7Var.n0;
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

    public on1(zu7 zu7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = zu7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
