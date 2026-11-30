package defpackage;

import android.content.DialogInterface;
public final class ucb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jeb b;

    public ucb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.x(4, false);
                    return;
                }
                return;
            default:
                jebVar.Y0.x(3, false);
                jebVar.r0 = null;
                return;
        }
    }
}
