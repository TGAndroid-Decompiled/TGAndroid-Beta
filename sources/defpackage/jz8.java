package defpackage;

import android.content.Context;
public final class jz8 extends q0b {
    public final byte u3;
    public final kz8 v3;

    public jz8(kz8 kz8Var, Context context, int i, long j, stb stbVar, byte b) {
        super(context, i, j, stbVar, null);
        this.u3 = b;
        this.v3 = kz8Var;
    }

    @Override
    public final b41 j() {
        byte b = this.u3;
        kz8 kz8Var = this.v3;
        switch (b) {
            case 0:
                return b41.b0(kz8Var.a.a);
            case 1:
                return b41.b0(kz8Var.a.a);
            default:
                return b41.b0(kz8Var.a.a);
        }
    }
}
