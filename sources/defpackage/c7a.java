package defpackage;

import android.content.DialogInterface;
public final class c7a implements DialogInterface.OnDismissListener {
    public final byte a;
    public final r7a b;

    public c7a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.N0 = null;
                return;
            default:
                r7aVar.dismiss();
                return;
        }
    }
}
