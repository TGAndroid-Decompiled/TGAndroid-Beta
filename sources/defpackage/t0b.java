package defpackage;

import android.content.DialogInterface;
public final class t0b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final c3b b;

    public t0b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.e2.setLoading(false);
                return;
            default:
                c3bVar.e2.setLoading(false);
                return;
        }
    }
}
