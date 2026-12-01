package defpackage;

import android.content.Context;
public final class fx7 implements vhc {
    public final byte a;
    public final Context b;
    public final int c;
    public final atb d;
    public final uw7 e;
    public final Boolean f;

    public fx7(Context context, int i, atb atbVar, uw7 uw7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = atbVar;
        this.e = uw7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uw7 uw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                p31 j2 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                p31 j3 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                p31 j4 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
