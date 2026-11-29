package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class lbb implements Runnable {
    public final byte a;
    public final pbb b;

    public lbb(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = pbbVar.T1.d.getText().toString();
                pbbVar.d2 = ConnectionsManager.getInstance(pbbVar.a).sendRequest(getwebpagepreview, new qs9(pbbVar, (byte) 13));
                return;
            case 1:
                pbbVar.d1();
                return;
            default:
                iv3 iv3Var = pbbVar.T1;
                if (pbbVar.isShowing()) {
                    iv3Var.d.requestFocus();
                    hm.E3(iv3Var.d);
                    return;
                }
                return;
        }
    }
}
