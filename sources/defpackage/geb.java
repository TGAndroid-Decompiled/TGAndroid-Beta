package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class geb implements Runnable {
    public final byte a;
    public final leb b;

    public geb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = lebVar.P1.d.getText().toString();
                lebVar.Z1 = ConnectionsManager.getInstance(lebVar.a).sendRequest(getwebpagepreview, new hv9(lebVar, (byte) 13));
                return;
            case 1:
                lebVar.X0();
                return;
            default:
                bw3 bw3Var = lebVar.P1;
                if (lebVar.isShowing()) {
                    bw3Var.d.requestFocus();
                    ol.F3(bw3Var.d);
                    return;
                }
                return;
        }
    }
}
