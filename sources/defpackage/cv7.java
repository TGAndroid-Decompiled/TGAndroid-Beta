package defpackage;

import android.content.Context;
public final class cv7 implements rfc {
    public final byte a;
    public final Context b;
    public final int c;
    public final wqb d;
    public final ru7 e;
    public final Boolean f;

    public cv7(Context context, int i, wqb wqbVar, ru7 ru7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wqbVar;
        this.e = ru7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ru7 ru7Var = this.e;
        switch (b) {
            case 0:
                d41 j = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                d41 j2 = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                d41 j3 = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                d41 j4 = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
