package defpackage;

import android.content.Context;
public final class msa {
    public final int a;
    public final int b;
    public final lsa c;
    public final ksa d;
    public final nsa e;

    public msa(nsa nsaVar, Context context, int i) {
        this.e = nsaVar;
        this.b = i;
        int i2 = nsaVar.t2;
        nsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new lsa(this, context, i);
        this.d = new ksa(nsaVar, context, i, false);
    }
}
