package defpackage;

import android.content.Context;
public final class dod implements kv2, oz3 {
    public dod(Context context) {
    }

    @Override
    public final lf0 a(Context context, String str, nz3 nz3Var) {
        lf0 lf0Var = new lf0();
        int a = nz3Var.a(context, str, true);
        lf0Var.b = a;
        if (a != 0) {
            lf0Var.c = 1;
            return lf0Var;
        }
        int b = nz3Var.b(context, str);
        lf0Var.a = b;
        if (b != 0) {
            lf0Var.c = -1;
        }
        return lf0Var;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        return new qc4(pq2Var.c(tt7.class));
    }
}
