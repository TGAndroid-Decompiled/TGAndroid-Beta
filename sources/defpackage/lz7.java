package defpackage;

import android.content.Context;
public final class lz7 implements mkc {
    public final byte a;
    public final Context b;
    public final int c;
    public final nvb d;
    public final az7 e;
    public final Boolean f;

    public lz7(Context context, int i, nvb nvbVar, az7 az7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = nvbVar;
        this.e = az7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        az7 az7Var = this.e;
        switch (b) {
            case 0:
                h41 j = az7Var.j();
                wz7.u(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                h41 j2 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                h41 j3 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                h41 j4 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
