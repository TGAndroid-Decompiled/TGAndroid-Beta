package defpackage;

import android.content.DialogInterface;
public final class nz9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final c0a b;

    public nz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.K0 = null;
                return;
            default:
                c0aVar.dismiss();
                return;
        }
    }
}
