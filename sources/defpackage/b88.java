package defpackage;

import android.content.Context;
public final class b88 implements cxc {
    public final byte a;
    public final Context b;
    public final int c;
    public final z6c d;
    public final a88 e;

    public b88(Context context, int i, z6c z6cVar, a88 a88Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = z6cVar;
        this.e = a88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a88 a88Var = this.e;
        switch (b) {
            case 0:
                b61 j = a88Var.j();
                b98.v(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                b61 j2 = a88Var.j();
                b98.v(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
