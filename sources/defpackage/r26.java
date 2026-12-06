package defpackage;

import android.content.DialogInterface;
public final class r26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final lua c;
    public final Object d;

    public r26(lua luaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = luaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        lua luaVar = this.c;
        switch (b) {
            case 0:
                i36 i36Var = (i36) luaVar;
                if (i36Var.A1 == ((w26) obj)) {
                    i36Var.A1 = null;
                }
                i36Var.k0(false);
                i36Var.y0(i);
                return;
            default:
                q38 q38Var = (q38) luaVar;
                q38Var.O1 = null;
                if (((boolean[]) obj)[0]) {
                    q38Var.s0(false);
                }
                q38Var.L0(i);
                return;
        }
    }
}
