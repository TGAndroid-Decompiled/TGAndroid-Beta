package defpackage;

import android.content.Context;
public final class eoa {
    public final int a;
    public final int b;
    public final doa c;
    public final coa d;
    public final foa e;

    public eoa(foa foaVar, Context context, int i) {
        this.e = foaVar;
        this.b = i;
        int i2 = foaVar.o2;
        foaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new doa(this, context, i);
        this.d = new coa(foaVar, context, i, false);
    }
}
