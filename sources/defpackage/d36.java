package defpackage;

import android.content.DialogInterface;
public final class d36 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final h36 b;
    public final boolean c;

    public d36(h36 h36Var, boolean z, byte b) {
        this.a = b;
        this.b = h36Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        h36 h36Var = this.b;
        switch (b) {
            case 0:
                h36.A0(h36Var.getContext(), h36Var.m1, h36Var.r1, z);
                return;
            default:
                h36.A0(h36Var.getContext(), h36Var.m1, h36Var.r1, z);
                return;
        }
    }
}
