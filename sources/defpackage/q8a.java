package defpackage;

import android.content.DialogInterface;
public final class q8a implements DialogInterface.OnDismissListener {
    public final byte a;
    public final f9a b;

    public q8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.N0 = null;
                return;
            default:
                f9aVar.dismiss();
                return;
        }
    }
}
