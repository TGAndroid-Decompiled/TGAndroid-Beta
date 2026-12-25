package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class cp1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final r28 e;

    public cp1(wx1 wx1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = wx1Var;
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
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                ((wx1) r28Var).k9(j, z2, z);
                return;
            case 1:
                os2 os2Var = (os2) r28Var;
                String M0 = uo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                el.s0(os2Var, M0, uo6.M0(i, null), uo6.M0(2131745885, null), true, new is2(os2Var, j, (byte) 0));
                return;
            case 2:
                ot2 ot2Var = (ot2) r28Var;
                Context context = ot2Var.getContext();
                z6c z6cVar = ot2Var.K0;
                String M02 = uo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                ef M = el.M(context, z6cVar, M02, uo6.M0(i, null), uo6.M0(2131745885, null), new jv(ot2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                    return;
                }
                return;
            default:
                cq7 cq7Var = (cq7) r28Var;
                if (z2) {
                    arrayList = cq7Var.r0;
                } else {
                    arrayList = cq7Var.q0;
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

    public cp1(r28 r28Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = r28Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
