package defpackage;

import android.content.Context;
public final class toa {
    public final int a;
    public final int b;
    public final soa c;
    public final roa d;
    public final uoa e;

    public toa(uoa uoaVar, Context context, int i) {
        this.e = uoaVar;
        this.b = i;
        int i2 = uoaVar.o2;
        uoaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new soa(this, context, i);
        this.d = new roa(uoaVar, context, i, false);
    }
}
