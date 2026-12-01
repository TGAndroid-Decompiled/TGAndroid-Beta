package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class kdb implements Runnable {
    public final byte a;
    public final odb b;

    public kdb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = odbVar.P1.d.getText().toString();
                odbVar.Z1 = ConnectionsManager.getInstance(odbVar.a).sendRequest(getwebpagepreview, new ou9(odbVar, (byte) 13));
                return;
            case 1:
                odbVar.X0();
                return;
            default:
                hv3 hv3Var = odbVar.P1;
                if (odbVar.isShowing()) {
                    hv3Var.d.requestFocus();
                    gl.F3(hv3Var.d);
                    return;
                }
                return;
        }
    }
}
