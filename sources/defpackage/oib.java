package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class oib implements Runnable {
    public final byte a;
    public final sib b;

    public oib(sib sibVar, byte b) {
        this.a = b;
        this.b = sibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sib sibVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = sibVar.P1.d.getText().toString();
                sibVar.Z1 = ConnectionsManager.getInstance(sibVar.a).sendRequest(getwebpagepreview, new uv9(sibVar, (byte) 14));
                return;
            case 1:
                sibVar.X0();
                return;
            default:
                zw3 zw3Var = sibVar.P1;
                if (sibVar.isShowing()) {
                    zw3Var.d.requestFocus();
                    bm.H3(zw3Var.d);
                    return;
                }
                return;
        }
    }
}
