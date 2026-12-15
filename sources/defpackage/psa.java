package defpackage;

import android.content.Context;
public final class psa {
    public final int a;
    public final int b;
    public final osa c;
    public final nsa d;
    public final qsa e;

    public psa(qsa qsaVar, Context context, int i) {
        this.e = qsaVar;
        this.b = i;
        int i2 = qsaVar.t2;
        qsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new osa(this, context, i);
        this.d = new nsa(qsaVar, context, i, false);
    }
}
