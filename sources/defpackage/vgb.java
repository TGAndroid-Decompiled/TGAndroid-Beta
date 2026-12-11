package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class vgb implements Runnable {
    public final byte a;
    public final zgb b;

    public vgb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = zgbVar.P1.d.getText().toString();
                zgbVar.Z1 = ConnectionsManager.getInstance(zgbVar.a).sendRequest(getwebpagepreview, new lu9(zgbVar, (byte) 14));
                return;
            case 1:
                zgbVar.X0();
                return;
            default:
                jw3 jw3Var = zgbVar.P1;
                if (zgbVar.isShowing()) {
                    jw3Var.d.requestFocus();
                    am.H3(jw3Var.d);
                    return;
                }
                return;
        }
    }
}
