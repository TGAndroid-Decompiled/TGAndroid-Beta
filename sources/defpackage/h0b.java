package defpackage;

import android.content.DialogInterface;
public final class h0b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final m2b b;

    public h0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.b2.setLoading(false);
                return;
            default:
                m2bVar.b2.setLoading(false);
                return;
        }
    }
}
