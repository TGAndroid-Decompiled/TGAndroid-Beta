package defpackage;

import android.content.DialogInterface;
public final class hz5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final lz5 b;
    public final boolean c;

    public hz5(lz5 lz5Var, boolean z, byte b) {
        this.a = b;
        this.b = lz5Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        lz5 lz5Var = this.b;
        switch (b) {
            case 0:
                lz5.z0(lz5Var.getContext(), lz5Var.j1, lz5Var.o1, z);
                return;
            default:
                lz5.z0(lz5Var.getContext(), lz5Var.j1, lz5Var.o1, z);
                return;
        }
    }
}
