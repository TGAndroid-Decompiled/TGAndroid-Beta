package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class dbb implements Runnable {
    public final byte a;
    public final hbb b;

    public dbb(hbb hbbVar, byte b) {
        this.a = b;
        this.b = hbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hbb hbbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = hbbVar.T1.d.getText().toString();
                hbbVar.d2 = ConnectionsManager.getInstance(hbbVar.a).sendRequest(getwebpagepreview, new is9(hbbVar, (byte) 13));
                return;
            case 1:
                hbbVar.d1();
                return;
            default:
                ju3 ju3Var = hbbVar.T1;
                if (hbbVar.isShowing()) {
                    ju3Var.d.requestFocus();
                    gl.F3(ju3Var.d);
                    return;
                }
                return;
        }
    }
}
