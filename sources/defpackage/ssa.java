package defpackage;

import android.content.Context;
public final class ssa {
    public final int a;
    public final int b;
    public final rsa c;
    public final qsa d;
    public final tsa e;

    public ssa(tsa tsaVar, Context context, int i) {
        this.e = tsaVar;
        this.b = i;
        int i2 = tsaVar.t2;
        tsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new rsa(this, context, i);
        this.d = new qsa(tsaVar, context, i, false);
    }
}
