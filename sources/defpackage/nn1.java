package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class nn1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final uv7 e;

    public nn1(yv1 yv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = yv1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        byte b = this.a;
        int i = 2131751837;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        uv7 uv7Var = this.e;
        switch (b) {
            case 0:
                ((yv1) uv7Var).n9(j, z2, z);
                return;
            case 1:
                tp2 tp2Var = (tp2) uv7Var;
                String M0 = ki6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                qk.s0(tp2Var, M0, ki6.M0(i, null), ki6.M0(2131745885, null), true, new np2(tp2Var, j, (byte) 0));
                return;
            case 2:
                tq2 tq2Var = (tq2) uv7Var;
                Context context = tq2Var.getContext();
                wie wieVar = tq2Var.K0;
                String M02 = ki6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                ze M = qk.M(context, wieVar, M02, ki6.M0(i, null), ki6.M0(2131745885, null), new tu(tq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    return;
                }
                return;
            default:
                gj7 gj7Var = (gj7) uv7Var;
                if (z2) {
                    arrayList = gj7Var.r0;
                } else {
                    arrayList = gj7Var.q0;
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

    public nn1(uv7 uv7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = uv7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
