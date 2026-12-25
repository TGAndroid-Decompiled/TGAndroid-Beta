package defpackage;

import android.content.DialogInterface;
public final class q7a implements DialogInterface.OnDismissListener {
    public final byte a;
    public final f8a b;

    public q7a(f8a f8aVar, byte b) {
        this.a = b;
        this.b = f8aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        f8a f8aVar = this.b;
        switch (b) {
            case 0:
                f8aVar.N0 = null;
                return;
            default:
                f8aVar.dismiss();
                return;
        }
    }
}
