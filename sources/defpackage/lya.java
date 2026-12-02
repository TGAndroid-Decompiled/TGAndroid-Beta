package defpackage;

import android.content.DialogInterface;
public final class lya implements DialogInterface.OnDismissListener {
    public final byte a;
    public final q0b b;

    public lya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.b2.setLoading(false);
                return;
            default:
                q0bVar.b2.setLoading(false);
                return;
        }
    }
}
