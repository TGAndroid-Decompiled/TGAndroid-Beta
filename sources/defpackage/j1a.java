package defpackage;

import android.content.DialogInterface;
public final class j1a implements DialogInterface.OnDismissListener {
    public final byte a;
    public final y1a b;

    public j1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.K0 = null;
                return;
            default:
                y1aVar.dismiss();
                return;
        }
    }
}
