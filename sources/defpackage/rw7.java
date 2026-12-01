package defpackage;

import android.content.Context;
public final class rw7 implements phc {
    public final byte a;
    public final Context b;
    public final int c;
    public final vsb d;
    public final qw7 e;

    public rw7(Context context, int i, vsb vsbVar, qw7 qw7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = vsbVar;
        this.e = qw7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qw7 qw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = qw7Var.j();
                mx7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                p31 j2 = qw7Var.j();
                mx7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
