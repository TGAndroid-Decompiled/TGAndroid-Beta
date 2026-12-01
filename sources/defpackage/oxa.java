package defpackage;

import android.content.DialogInterface;
public final class oxa implements DialogInterface.OnDismissListener {
    public final byte a;
    public final tza b;

    public oxa(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.b2.setLoading(false);
                return;
            default:
                tzaVar.b2.setLoading(false);
                return;
        }
    }
}
