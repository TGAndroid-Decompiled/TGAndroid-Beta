package defpackage;

import android.content.DialogInterface;
public final class fbb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ndb b;

    public fbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.e2.setLoading(false);
                return;
            default:
                ndbVar.e2.setLoading(false);
                return;
        }
    }
}
