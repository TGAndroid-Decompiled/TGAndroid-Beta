package defpackage;

import android.content.DialogInterface;
public final class sxa implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xza b;

    public sxa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.b2.setLoading(false);
                return;
            default:
                xzaVar.b2.setLoading(false);
                return;
        }
    }
}
