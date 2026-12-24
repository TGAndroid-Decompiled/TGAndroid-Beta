package defpackage;

import android.content.DialogInterface;
public final class h96 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final l96 b;
    public final boolean c;

    public h96(l96 l96Var, boolean z, byte b) {
        this.a = b;
        this.b = l96Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        l96 l96Var = this.b;
        switch (b) {
            case 0:
                l96.A0(l96Var.getContext(), l96Var.m1, l96Var.r1, z);
                return;
            default:
                l96.A0(l96Var.getContext(), l96Var.m1, l96Var.r1, z);
                return;
        }
    }
}
