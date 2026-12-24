package defpackage;

import android.content.DialogInterface;
public final class h4b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final o6b b;

    public h4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.b2.setLoading(false);
                return;
            default:
                o6bVar.b2.setLoading(false);
                return;
        }
    }
}
