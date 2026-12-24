package defpackage;

import android.content.Context;
public final class l28 implements cqc {
    public final byte a;
    public final Context b;
    public final int c;
    public final k0c d;
    public final k28 e;

    public l28(Context context, int i, k0c k0cVar, k28 k28Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = k0cVar;
        this.e = k28Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k28 k28Var = this.e;
        switch (b) {
            case 0:
                j41 j = k28Var.j();
                l38.v(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                j41 j2 = k28Var.j();
                l38.v(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
