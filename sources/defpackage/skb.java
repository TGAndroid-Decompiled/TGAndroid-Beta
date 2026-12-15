package defpackage;

import android.content.DialogInterface;
public final class skb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zlb b;

    public skb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.Y0.x(3, false);
                zlbVar.r0 = null;
                return;
            default:
                olb olbVar = zlbVar.Y0;
                if (olbVar != null) {
                    olbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
