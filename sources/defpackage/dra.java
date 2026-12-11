package defpackage;

import android.content.Context;
public final class dra {
    public final int a;
    public final int b;
    public final cra c;
    public final bra d;
    public final era e;

    public dra(era eraVar, Context context, int i) {
        this.e = eraVar;
        this.b = i;
        int i2 = eraVar.t2;
        eraVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new cra(this, context, i);
        this.d = new bra(eraVar, context, i, false);
    }
}
