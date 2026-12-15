package defpackage;

import android.content.DialogInterface;
public final class f2b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final p4b b;

    public f2b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.b2.setLoading(false);
                return;
            default:
                p4bVar.b2.setLoading(false);
                return;
        }
    }
}
