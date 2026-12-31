package defpackage;

import android.content.Context;
public final class sla {
    public final int a;
    public final int b;
    public final lka c;
    public final tla d;

    public sla(tla tlaVar, Context context, int i) {
        this.d = tlaVar;
        this.b = i;
        int i2 = tlaVar.d2;
        tlaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new lka(this, context, i);
    }
}
