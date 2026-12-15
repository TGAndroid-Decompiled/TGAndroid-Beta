package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class rib implements Runnable {
    public final byte a;
    public final vib b;

    public rib(vib vibVar, byte b) {
        this.a = b;
        this.b = vibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vib vibVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = vibVar.P1.d.getText().toString();
                vibVar.Z1 = ConnectionsManager.getInstance(vibVar.a).sendRequest(getwebpagepreview, new vv9(vibVar, (byte) 14));
                return;
            case 1:
                vibVar.X0();
                return;
            default:
                ax3 ax3Var = vibVar.P1;
                if (vibVar.isShowing()) {
                    ax3Var.d.requestFocus();
                    bm.H3(ax3Var.d);
                    return;
                }
                return;
        }
    }
}
