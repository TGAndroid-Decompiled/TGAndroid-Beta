package defpackage;

import android.content.DialogInterface;
public final class c06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final g06 b;
    public final boolean c;

    public c06(g06 g06Var, boolean z, byte b) {
        this.a = b;
        this.b = g06Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        g06 g06Var = this.b;
        switch (b) {
            case 0:
                g06.z0(g06Var.getContext(), g06Var.j1, g06Var.o1, z);
                return;
            default:
                g06.z0(g06Var.getContext(), g06Var.j1, g06Var.o1, z);
                return;
        }
    }
}
