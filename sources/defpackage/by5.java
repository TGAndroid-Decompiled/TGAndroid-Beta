package defpackage;

import android.content.DialogInterface;
public final class by5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final fy5 b;
    public final boolean c;

    public by5(fy5 fy5Var, boolean z, byte b) {
        this.a = b;
        this.b = fy5Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        fy5 fy5Var = this.b;
        switch (b) {
            case 0:
                fy5.F0(fy5Var.getContext(), fy5Var.n1, fy5Var.s1, z);
                return;
            default:
                fy5.F0(fy5Var.getContext(), fy5Var.n1, fy5Var.s1, z);
                return;
        }
    }
}
