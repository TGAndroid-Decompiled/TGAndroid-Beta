package defpackage;

import android.content.Context;
public final class l0b {
    public final int a;
    public final int b;
    public final k0b c;
    public final m0b d;

    public l0b(m0b m0bVar, Context context, int i) {
        this.d = m0bVar;
        this.b = i;
        int i2 = m0bVar.c2;
        m0bVar.c2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new k0b(this, context, i);
    }
}
