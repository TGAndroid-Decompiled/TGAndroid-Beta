package defpackage;

import android.content.DialogInterface;
public final class nwa implements DialogInterface.OnDismissListener {
    public final byte a;
    public final sya b;

    public nwa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.f2.setLoading(false);
                return;
            default:
                syaVar.f2.setLoading(false);
                return;
        }
    }
}
