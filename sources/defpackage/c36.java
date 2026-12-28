package defpackage;

import android.content.DialogInterface;
public final class c36 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final g36 b;
    public final boolean c;

    public c36(g36 g36Var, boolean z, byte b) {
        this.a = b;
        this.b = g36Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        g36 g36Var = this.b;
        switch (b) {
            case 0:
                g36.A0(g36Var.getContext(), g36Var.m1, g36Var.r1, z);
                return;
            default:
                g36.A0(g36Var.getContext(), g36Var.m1, g36Var.r1, z);
                return;
        }
    }
}
