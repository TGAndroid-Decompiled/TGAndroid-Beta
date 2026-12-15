package defpackage;

import android.content.DialogInterface;
public final class qz9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final f0a b;

    public qz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.K0 = null;
                return;
            default:
                f0aVar.dismiss();
                return;
        }
    }
}
