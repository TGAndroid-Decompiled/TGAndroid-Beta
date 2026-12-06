package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class fgb implements Runnable {
    public final byte a;
    public final jgb b;

    public fgb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = jgbVar.P1.d.getText().toString();
                jgbVar.Z1 = ConnectionsManager.getInstance(jgbVar.a).sendRequest(getwebpagepreview, new yt9(jgbVar, (byte) 14));
                return;
            case 1:
                jgbVar.X0();
                return;
            default:
                hw3 hw3Var = jgbVar.P1;
                if (jgbVar.isShowing()) {
                    hw3Var.d.requestFocus();
                    ul.G3(hw3Var.d);
                    return;
                }
                return;
        }
    }
}
