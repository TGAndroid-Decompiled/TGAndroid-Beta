package defpackage;

import android.content.DialogInterface;
public final class d56 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final vwa c;
    public final Object d;

    public d56(vwa vwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = vwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        vwa vwaVar = this.c;
        switch (b) {
            case 0:
                u56 u56Var = (u56) vwaVar;
                if (u56Var.F1 == ((j56) obj)) {
                    u56Var.F1 = null;
                }
                u56Var.k0(false);
                u56Var.y0(i);
                return;
            default:
                q78 q78Var = (q78) vwaVar;
                q78Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    q78Var.s0(false);
                }
                q78Var.L0(i);
                return;
        }
    }
}
