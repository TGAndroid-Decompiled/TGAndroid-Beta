package defpackage;

import android.content.DialogInterface;
public final class tm1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final bw1 b;

    public tm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.pc(false);
                return;
            default:
                bw1Var.pc(false);
                return;
        }
    }
}
