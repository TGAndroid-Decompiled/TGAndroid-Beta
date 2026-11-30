package defpackage;

import android.content.Context;
public final class qv7 implements ngc {
    public final byte a;
    public final Context b;
    public final int c;
    public final trb d;
    public final pv7 e;

    public qv7(Context context, int i, trb trbVar, pv7 pv7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = trbVar;
        this.e = pv7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pv7 pv7Var = this.e;
        switch (b) {
            case 0:
                e31 j = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                e31 j2 = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
