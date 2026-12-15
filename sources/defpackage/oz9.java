package defpackage;

import android.content.DialogInterface;
public final class oz9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final d0a b;

    public oz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.K0 = null;
                return;
            default:
                d0aVar.dismiss();
                return;
        }
    }
}
