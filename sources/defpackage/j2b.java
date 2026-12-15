package defpackage;

import android.content.DialogInterface;
public final class j2b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final t4b b;

    public j2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.b2.setLoading(false);
                return;
            default:
                t4bVar.b2.setLoading(false);
                return;
        }
    }
}
