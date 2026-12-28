package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.l;
public final class uu implements DialogInterface.OnDismissListener {
    public final byte a;
    public final l b;

    public uu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.o0 = null;
                return;
            default:
                lVar.c.e(true);
                return;
        }
    }
}
