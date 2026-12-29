package defpackage;

import android.content.DialogInterface;
public final class q0a implements DialogInterface.OnDismissListener {
    public final byte a;
    public final d1a b;

    public q0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.dismiss();
                return;
            default:
                d1aVar.N0 = null;
                return;
        }
    }
}
