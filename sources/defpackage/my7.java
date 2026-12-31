package defpackage;

import android.content.Context;
public final class my7 implements yjf {
    public final byte a;
    public final Context b;
    public final int c;
    public final wue d;
    public final ly7 e;

    public my7(Context context, int i, wue wueVar, ly7 ly7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wueVar;
        this.e = ly7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ly7 ly7Var = this.e;
        switch (b) {
            case 0:
                j41 j = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                j41 j2 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
