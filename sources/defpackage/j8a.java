package defpackage;

import android.content.DialogInterface;
public final class j8a implements DialogInterface.OnDismissListener {
    public final byte a;
    public final y8a b;

    public j8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.N0 = null;
                return;
            default:
                y8aVar.dismiss();
                return;
        }
    }
}
