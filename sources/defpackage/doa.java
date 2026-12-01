package defpackage;

import android.content.Context;
public final class doa {
    public final int a;
    public final int b;
    public final coa c;
    public final boa d;
    public final eoa e;

    public doa(eoa eoaVar, Context context, int i) {
        this.e = eoaVar;
        this.b = i;
        int i2 = eoaVar.o2;
        eoaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new coa(this, context, i);
        this.d = new boa(eoaVar, context, i, false);
    }
}
