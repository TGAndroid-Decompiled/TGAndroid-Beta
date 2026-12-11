package defpackage;

import android.content.DialogInterface;
public final class u36 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final cva c;
    public final Object d;

    public u36(cva cvaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = cvaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                l46 l46Var = (l46) cvaVar;
                if (l46Var.A1 == ((z36) obj)) {
                    l46Var.A1 = null;
                }
                l46Var.k0(false);
                l46Var.y0(i);
                return;
            default:
                m48 m48Var = (m48) cvaVar;
                m48Var.O1 = null;
                if (((boolean[]) obj)[0]) {
                    m48Var.s0(false);
                }
                m48Var.L0(i);
                return;
        }
    }
}
