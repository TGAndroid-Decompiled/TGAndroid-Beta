package defpackage;

import android.content.DialogInterface;
public final class en1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final kw1 b;

    public en1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.qc(false);
                return;
            default:
                kw1Var.qc(false);
                return;
        }
    }
}
