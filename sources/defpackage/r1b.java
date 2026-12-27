package defpackage;

import android.content.Context;
public final class r1b {
    public final int a;
    public final int b;
    public final q1b c;
    public final s1b d;

    public r1b(s1b s1bVar, Context context, int i) {
        this.d = s1bVar;
        this.b = i;
        int i2 = s1bVar.d2;
        s1bVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new q1b(this, context, i);
    }
}
