package defpackage;

import android.content.Context;
public final class qsa {
    public final int a;
    public final int b;
    public final psa c;
    public final osa d;
    public final rsa e;

    public qsa(rsa rsaVar, Context context, int i) {
        this.e = rsaVar;
        this.b = i;
        int i2 = rsaVar.t2;
        rsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new psa(this, context, i);
        this.d = new osa(rsaVar, context, i, false);
    }
}
