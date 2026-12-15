package defpackage;

import android.content.DialogInterface;
public final class u26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final y26 b;
    public final boolean c;

    public u26(y26 y26Var, boolean z, byte b) {
        this.a = b;
        this.b = y26Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        y26 y26Var = this.b;
        switch (b) {
            case 0:
                y26.z0(y26Var.getContext(), y26Var.j1, y26Var.o1, z);
                return;
            default:
                y26.z0(y26Var.getContext(), y26Var.j1, y26Var.o1, z);
                return;
        }
    }
}
