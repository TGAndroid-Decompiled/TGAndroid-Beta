package defpackage;

import android.content.DialogInterface;
public final class r26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final v26 b;
    public final boolean c;

    public r26(v26 v26Var, boolean z, byte b) {
        this.a = b;
        this.b = v26Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        v26 v26Var = this.b;
        switch (b) {
            case 0:
                v26.z0(v26Var.getContext(), v26Var.j1, v26Var.o1, z);
                return;
            default:
                v26.z0(v26Var.getContext(), v26Var.j1, v26Var.o1, z);
                return;
        }
    }
}
