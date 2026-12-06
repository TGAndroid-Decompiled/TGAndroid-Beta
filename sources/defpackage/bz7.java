package defpackage;

import android.content.Context;
public final class bz7 implements mkc {
    public final byte a;
    public final Context b;
    public final int c;
    public final nvb d;
    public final az7 e;

    public bz7(Context context, int i, nvb nvbVar, az7 az7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = nvbVar;
        this.e = az7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        az7 az7Var = this.e;
        switch (b) {
            case 0:
                h41 j = az7Var.j();
                wz7.u(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                h41 j2 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
