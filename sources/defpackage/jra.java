package defpackage;

import android.content.Context;
public final class jra {
    public final int a;
    public final int b;
    public final ira c;
    public final hra d;
    public final kra e;

    public jra(kra kraVar, Context context, int i) {
        this.e = kraVar;
        this.b = i;
        int i2 = kraVar.t2;
        kraVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new ira(this, context, i);
        this.d = new hra(kraVar, context, i, false);
    }
}
