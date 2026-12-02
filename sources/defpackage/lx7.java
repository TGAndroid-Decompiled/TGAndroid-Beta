package defpackage;

import android.content.Context;
public final class lx7 implements qic {
    public final byte a;
    public final Context b;
    public final int c;
    public final stb d;
    public final kx7 e;

    public lx7(Context context, int i, stb stbVar, kx7 kx7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = stbVar;
        this.e = kx7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kx7 kx7Var = this.e;
        switch (b) {
            case 0:
                b41 j = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                b41 j2 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
