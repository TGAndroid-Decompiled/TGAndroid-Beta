package defpackage;

import android.content.Context;
public final class tqa {
    public final int a;
    public final int b;
    public final hpa c;
    public final uqa d;

    public tqa(uqa uqaVar, Context context, int i) {
        this.d = uqaVar;
        this.b = i;
        int i2 = uqaVar.d2;
        uqaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new hpa(this, context, i);
    }
}
