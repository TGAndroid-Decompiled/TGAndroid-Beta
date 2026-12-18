package defpackage;

import android.content.Context;
public final class j78 implements yvc {
    public final byte a;
    public final Context b;
    public final int c;
    public final f6c d;
    public final i78 e;

    public j78(Context context, int i, f6c f6cVar, i78 i78Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = f6cVar;
        this.e = i78Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        i78 i78Var = this.e;
        switch (b) {
            case 0:
                d51 j = i78Var.j();
                j88.v(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                d51 j2 = i78Var.j();
                j88.v(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
