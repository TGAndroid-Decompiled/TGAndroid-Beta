package defpackage;

import android.content.Context;
public final class boa {
    public final int a;
    public final int b;
    public final aoa c;
    public final zna d;
    public final coa e;

    public boa(coa coaVar, Context context, int i) {
        this.e = coaVar;
        this.b = i;
        int i2 = coaVar.o2;
        coaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new aoa(this, context, i);
        this.d = new zna(coaVar, context, i, false);
    }
}
