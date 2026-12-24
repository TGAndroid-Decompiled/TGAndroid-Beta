package defpackage;

import android.content.DialogInterface;
public final class hb6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final j6b c;
    public final Object d;

    public hb6(j6b j6bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = j6bVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        j6b j6bVar = this.c;
        switch (b) {
            case 0:
                zb6 zb6Var = (zb6) j6bVar;
                if (zb6Var.F1 == ((nb6) obj)) {
                    zb6Var.F1 = null;
                }
                zb6Var.k0(false);
                zb6Var.y0(i);
                return;
            default:
                xd8 xd8Var = (xd8) j6bVar;
                xd8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    xd8Var.s0(false);
                }
                xd8Var.L0(i);
                return;
        }
    }
}
