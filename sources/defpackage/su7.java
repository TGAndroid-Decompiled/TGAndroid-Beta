package defpackage;

import android.content.Context;
public final class su7 implements rfc {
    public final byte a;
    public final Context b;
    public final int c;
    public final wqb d;
    public final ru7 e;

    public su7(Context context, int i, wqb wqbVar, ru7 ru7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wqbVar;
        this.e = ru7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ru7 ru7Var = this.e;
        switch (b) {
            case 0:
                d41 j = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                d41 j2 = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
