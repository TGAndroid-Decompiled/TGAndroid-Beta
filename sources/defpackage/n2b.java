package defpackage;

import android.content.DialogInterface;
public final class n2b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final v4b b;

    public n2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.e2.setLoading(false);
                return;
            default:
                v4bVar.e2.setLoading(false);
                return;
        }
    }
}
