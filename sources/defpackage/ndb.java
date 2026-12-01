package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class ndb implements Runnable {
    public final byte a;
    public final rdb b;

    public ndb(rdb rdbVar, byte b) {
        this.a = b;
        this.b = rdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rdb rdbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = rdbVar.P1.d.getText().toString();
                rdbVar.Z1 = ConnectionsManager.getInstance(rdbVar.a).sendRequest(getwebpagepreview, new ru9(rdbVar, (byte) 13));
                return;
            case 1:
                rdbVar.X0();
                return;
            default:
                iv3 iv3Var = rdbVar.P1;
                if (rdbVar.isShowing()) {
                    iv3Var.d.requestFocus();
                    gl.F3(iv3Var.d);
                    return;
                }
                return;
        }
    }
}
