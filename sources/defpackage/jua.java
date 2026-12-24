package defpackage;

import android.content.Context;
public final class jua {
    public final int a;
    public final int b;
    public final iua c;
    public final kua d;

    public jua(kua kuaVar, Context context, int i) {
        this.d = kuaVar;
        this.b = i;
        int i2 = kuaVar.a2;
        kuaVar.a2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new iua(this, context, i);
    }
}
