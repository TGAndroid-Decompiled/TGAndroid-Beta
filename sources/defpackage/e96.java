package defpackage;

import android.content.DialogInterface;
public final class e96 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final i96 b;
    public final boolean c;

    public e96(i96 i96Var, boolean z, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96.A0(i96Var.getContext(), i96Var.m1, i96Var.r1, z);
                return;
            default:
                i96.A0(i96Var.getContext(), i96Var.m1, i96Var.r1, z);
                return;
        }
    }
}
