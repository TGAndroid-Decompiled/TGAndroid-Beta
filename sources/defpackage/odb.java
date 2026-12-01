package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class odb implements Runnable {
    public final byte a;
    public final tdb b;

    public odb(tdb tdbVar, byte b) {
        this.a = b;
        this.b = tdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tdb tdbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = tdbVar.P1.d.getText().toString();
                tdbVar.Z1 = ConnectionsManager.getInstance(tdbVar.a).sendRequest(getwebpagepreview, new su9(tdbVar, (byte) 13));
                return;
            case 1:
                tdbVar.X0();
                return;
            default:
                hv3 hv3Var = tdbVar.P1;
                if (tdbVar.isShowing()) {
                    hv3Var.d.requestFocus();
                    gl.F3(hv3Var.d);
                    return;
                }
                return;
        }
    }
}
