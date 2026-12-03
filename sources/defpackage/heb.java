package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class heb implements Runnable {
    public final byte a;
    public final meb b;

    public heb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = mebVar.P1.d.getText().toString();
                mebVar.Z1 = ConnectionsManager.getInstance(mebVar.a).sendRequest(getwebpagepreview, new iv9(mebVar, (byte) 13));
                return;
            case 1:
                mebVar.X0();
                return;
            default:
                cw3 cw3Var = mebVar.P1;
                if (mebVar.isShowing()) {
                    cw3Var.d.requestFocus();
                    pl.G3(cw3Var.d);
                    return;
                }
                return;
        }
    }
}
