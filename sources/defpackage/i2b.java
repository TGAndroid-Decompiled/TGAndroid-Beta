package defpackage;

import android.content.DialogInterface;
public final class i2b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final s4b b;

    public i2b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.b2.setLoading(false);
                return;
            default:
                s4bVar.b2.setLoading(false);
                return;
        }
    }
}
