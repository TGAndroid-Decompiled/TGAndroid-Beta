package defpackage;

import android.content.DialogInterface;
public final class mva implements DialogInterface.OnDismissListener {
    public final byte a;
    public final sxa b;

    public mva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.f2.setLoading(false);
                return;
            default:
                sxaVar.f2.setLoading(false);
                return;
        }
    }
}
