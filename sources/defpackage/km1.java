package defpackage;

import android.content.DialogInterface;
public final class km1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final wu1 b;

    public km1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.Gc(false);
                return;
            default:
                wu1Var.Gc(false);
                return;
        }
    }
}
