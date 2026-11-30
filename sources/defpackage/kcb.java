package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class kcb implements Runnable {
    public final byte a;
    public final ocb b;

    public kcb(ocb ocbVar, byte b) {
        this.a = b;
        this.b = ocbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ocb ocbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = ocbVar.T1.d.getText().toString();
                ocbVar.d2 = ConnectionsManager.getInstance(ocbVar.a).sendRequest(getwebpagepreview, new pt9(ocbVar, (byte) 13));
                return;
            case 1:
                ocbVar.d1();
                return;
            default:
                nu3 nu3Var = ocbVar.T1;
                if (ocbVar.isShowing()) {
                    nu3Var.d.requestFocus();
                    hl.F3(nu3Var.d);
                    return;
                }
                return;
        }
    }
}
