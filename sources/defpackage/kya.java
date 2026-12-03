package defpackage;

import android.content.DialogInterface;
public final class kya implements DialogInterface.OnDismissListener {
    public final byte a;
    public final p0b b;

    public kya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.b2.setLoading(false);
                return;
            default:
                p0bVar.b2.setLoading(false);
                return;
        }
    }
}
