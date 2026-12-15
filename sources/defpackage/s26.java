package defpackage;

import android.content.DialogInterface;
public final class s26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final w26 b;
    public final boolean c;

    public s26(w26 w26Var, boolean z, byte b) {
        this.a = b;
        this.b = w26Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        w26 w26Var = this.b;
        switch (b) {
            case 0:
                w26.z0(w26Var.getContext(), w26Var.j1, w26Var.o1, z);
                return;
            default:
                w26.z0(w26Var.getContext(), w26Var.j1, w26Var.o1, z);
                return;
        }
    }
}
