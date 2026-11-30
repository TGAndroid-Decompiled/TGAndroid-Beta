package defpackage;

import android.content.DialogInterface;
public final class gx5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final kx5 b;
    public final boolean c;

    public gx5(kx5 kx5Var, boolean z, byte b) {
        this.a = b;
        this.b = kx5Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        kx5 kx5Var = this.b;
        switch (b) {
            case 0:
                kx5.F0(kx5Var.getContext(), kx5Var.n1, kx5Var.s1, z);
                return;
            default:
                kx5.F0(kx5Var.getContext(), kx5Var.n1, kx5Var.s1, z);
                return;
        }
    }
}
