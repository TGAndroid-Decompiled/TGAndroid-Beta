package defpackage;

import android.content.DialogInterface;
public final class rz5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wz5 b;
    public final boolean c;

    public rz5(wz5 wz5Var, boolean z, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5.z0(wz5Var.getContext(), wz5Var.m1, wz5Var.r1, z);
                return;
            default:
                wz5.z0(wz5Var.getContext(), wz5Var.m1, wz5Var.r1, z);
                return;
        }
    }
}
