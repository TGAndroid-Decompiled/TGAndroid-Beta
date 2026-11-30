package defpackage;

import android.content.DialogInterface;
public final class jy5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ny5 b;
    public final boolean c;

    public jy5(ny5 ny5Var, boolean z, byte b) {
        this.a = b;
        this.b = ny5Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                ny5.F0(ny5Var.getContext(), ny5Var.n1, ny5Var.s1, z);
                return;
            default:
                ny5.F0(ny5Var.getContext(), ny5Var.n1, ny5Var.s1, z);
                return;
        }
    }
}
