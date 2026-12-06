package defpackage;

import android.content.DialogInterface;
public final class r06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final v06 b;
    public final boolean c;

    public r06(v06 v06Var, boolean z, byte b) {
        this.a = b;
        this.b = v06Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                v06.z0(v06Var.getContext(), v06Var.j1, v06Var.o1, z);
                return;
            default:
                v06.z0(v06Var.getContext(), v06Var.j1, v06Var.o1, z);
                return;
        }
    }
}
