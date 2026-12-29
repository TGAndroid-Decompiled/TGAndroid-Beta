package defpackage;

import android.content.Context;
public final class v28 implements ubf {
    public final byte a;
    public final Context b;
    public final int c;
    public final ule d;
    public final u28 e;

    public v28(Context context, int i, ule uleVar, u28 u28Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = uleVar;
        this.e = u28Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u28 u28Var = this.e;
        switch (b) {
            case 0:
                v41 i = u28Var.i();
                v38.v(this.b, this.c, this.d, i, (String) obj, null);
                return;
            default:
                v41 i2 = u28Var.i();
                v38.v(this.b, this.c, this.d, i2, (String) obj, null);
                return;
        }
    }
}
