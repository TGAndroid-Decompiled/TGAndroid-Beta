package defpackage;

import android.content.Context;
public final class soa {
    public final int a;
    public final int b;
    public final roa c;
    public final qoa d;
    public final toa e;

    public soa(toa toaVar, Context context, int i) {
        this.e = toaVar;
        this.b = i;
        int i2 = toaVar.o2;
        toaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new roa(this, context, i);
        this.d = new qoa(toaVar, context, i, false);
    }
}
