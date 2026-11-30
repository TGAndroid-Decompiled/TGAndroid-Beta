package defpackage;

import android.content.Context;
public final class rla {
    public final int a;
    public final int b;
    public final qla c;
    public final pla d;
    public final sla e;

    public rla(sla slaVar, Context context, int i) {
        this.e = slaVar;
        this.b = i;
        int i2 = slaVar.o2;
        slaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new qla(this, context, i);
        this.d = new pla(slaVar, context, i, false);
    }
}
