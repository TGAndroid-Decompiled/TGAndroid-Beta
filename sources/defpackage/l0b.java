package defpackage;

import android.content.DialogInterface;
public final class l0b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final d3b b;

    public l0b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.b2.setLoading(false);
                return;
            default:
                d3bVar.b2.setLoading(false);
                return;
        }
    }
}
