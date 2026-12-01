package defpackage;

import android.content.DialogInterface;
public final class rxa implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wza b;

    public rxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.b2.setLoading(false);
                return;
            default:
                wzaVar.b2.setLoading(false);
                return;
        }
    }
}
