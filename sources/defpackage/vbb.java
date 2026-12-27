package defpackage;

import android.content.DialogInterface;
public final class vbb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final geb b;

    public vbb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.e2.setLoading(false);
                return;
            default:
                gebVar.e2.setLoading(false);
                return;
        }
    }
}
