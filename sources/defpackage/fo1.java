package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class fo1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final r18 e;

    public fo1(zw1 zw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = zw1Var;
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
        r18 r18Var = this.e;
        switch (b) {
            case 0:
                ((zw1) r18Var).g9(j, z2, z);
                return;
            case 1:
                nr2 nr2Var = (nr2) r18Var;
                String M0 = on6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                ek.s0(nr2Var, M0, on6.M0(i, null), on6.M0(2131745927, null), true, new hr2(nr2Var, j, (byte) 0));
                return;
            case 2:
                ns2 ns2Var = (ns2) r18Var;
                Context context = ns2Var.getContext();
                f6c f6cVar = ns2Var.K0;
                String M02 = on6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                ee M = ek.M(context, f6cVar, M02, on6.M0(i, null), on6.M0(2131745927, null), new ju(ns2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    return;
                }
                return;
            default:
                ep7 ep7Var = (ep7) r18Var;
                if (z2) {
                    arrayList = ep7Var.r0;
                } else {
                    arrayList = ep7Var.q0;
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

    public fo1(r18 r18Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = r18Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
