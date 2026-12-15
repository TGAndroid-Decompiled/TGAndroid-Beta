package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class tib implements Runnable {
    public final byte a;
    public final xib b;

    public tib(xib xibVar, byte b) {
        this.a = b;
        this.b = xibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = xibVar.P1.d.getText().toString();
                xibVar.Z1 = ConnectionsManager.getInstance(xibVar.a).sendRequest(getwebpagepreview, new xv9(xibVar, (byte) 14));
                return;
            case 1:
                xibVar.X0();
                return;
            default:
                ax3 ax3Var = xibVar.P1;
                if (xibVar.isShowing()) {
                    ax3Var.d.requestFocus();
                    bm.H3(ax3Var.d);
                    return;
                }
                return;
        }
    }
}
