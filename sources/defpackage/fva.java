package defpackage;

import android.content.DialogInterface;
public final class fva implements DialogInterface.OnDismissListener {
    public final byte a;
    public final kxa b;

    public fva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.f2.setLoading(false);
                return;
            default:
                kxaVar.f2.setLoading(false);
                return;
        }
    }
}
