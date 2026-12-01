package defpackage;

import android.content.Context;
public final class bx7 implements phc {
    public final byte a;
    public final Context b;
    public final int c;
    public final vsb d;
    public final qw7 e;
    public final Boolean f;

    public bx7(Context context, int i, vsb vsbVar, qw7 qw7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = vsbVar;
        this.e = qw7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qw7 qw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = qw7Var.j();
                mx7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                p31 j2 = qw7Var.j();
                mx7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                p31 j3 = qw7Var.j();
                mx7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                p31 j4 = qw7Var.j();
                mx7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
