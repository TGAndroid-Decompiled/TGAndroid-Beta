package defpackage;

import android.content.Context;
public final class nqa {
    public final int a;
    public final int b;
    public final mqa c;
    public final lqa d;
    public final oqa e;

    public nqa(oqa oqaVar, Context context, int i) {
        this.e = oqaVar;
        this.b = i;
        int i2 = oqaVar.t2;
        oqaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new mqa(this, context, i);
        this.d = new lqa(oqaVar, context, i, false);
    }
}
