package defpackage;

import android.content.DialogInterface;
public final class q0b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final h3b b;

    public q0b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.b2.setLoading(false);
                return;
            default:
                h3bVar.b2.setLoading(false);
                return;
        }
    }
}
