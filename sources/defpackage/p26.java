package defpackage;

import android.content.DialogInterface;
public final class p26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final t26 b;
    public final boolean c;

    public p26(t26 t26Var, boolean z, byte b) {
        this.a = b;
        this.b = t26Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                t26.z0(t26Var.getContext(), t26Var.j1, t26Var.o1, z);
                return;
            default:
                t26.z0(t26Var.getContext(), t26Var.j1, t26Var.o1, z);
                return;
        }
    }
}
