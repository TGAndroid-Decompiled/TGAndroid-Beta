package defpackage;

import android.content.Context;
public final class t88 implements qhe {
    public final byte a;
    public final Context b;
    public final int c;
    public final krd d;
    public final s88 e;

    public t88(Context context, int i, krd krdVar, s88 s88Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = krdVar;
        this.e = s88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        s88 s88Var = this.e;
        switch (b) {
            case 0:
                x51 j = s88Var.j();
                u98.v(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                x51 j2 = s88Var.j();
                u98.v(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
