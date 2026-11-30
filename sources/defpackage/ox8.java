package defpackage;

import android.content.Context;
public final class ox8 extends sya {
    public final byte y3;
    public final px8 z3;

    public ox8(px8 px8Var, Context context, int i, long j, trb trbVar, byte b) {
        super(context, i, j, trbVar, null);
        this.y3 = b;
        this.z3 = px8Var;
    }

    @Override
    public final e31 j() {
        byte b = this.y3;
        px8 px8Var = this.z3;
        switch (b) {
            case 0:
                return e31.b0(px8Var.a.a);
            case 1:
                return e31.b0(px8Var.a.a);
            default:
                return e31.b0(px8Var.a.a);
        }
    }
}
