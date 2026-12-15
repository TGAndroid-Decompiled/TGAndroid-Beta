package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class hib implements Runnable {
    public final byte a;
    public final lib b;

    public hib(lib libVar, byte b) {
        this.a = b;
        this.b = libVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lib libVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = libVar.P1.d.getText().toString();
                libVar.Z1 = ConnectionsManager.getInstance(libVar.a).sendRequest(getwebpagepreview, new rv9(libVar, (byte) 14));
                return;
            case 1:
                libVar.X0();
                return;
            default:
                xw3 xw3Var = libVar.P1;
                if (libVar.isShowing()) {
                    xw3Var.d.requestFocus();
                    bm.H3(xw3Var.d);
                    return;
                }
                return;
        }
    }
}
