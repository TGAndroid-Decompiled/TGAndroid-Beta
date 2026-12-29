package defpackage;

import android.content.Context;
public final class msa {
    public final int a;
    public final int b;
    public final ara c;
    public final nsa d;

    public msa(nsa nsaVar, Context context, int i) {
        this.d = nsaVar;
        this.b = i;
        int i2 = nsaVar.d2;
        nsaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new ara(this, context, i);
    }
}
