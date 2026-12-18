package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class kqb implements Runnable {
    public final byte a;
    public final oqb b;

    public kqb(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = oqbVar.S1.d.getText().toString();
                oqbVar.c2 = ConnectionsManager.getInstance(oqbVar.a).sendRequest(getwebpagepreview, new u2a(oqbVar, (byte) 14));
                return;
            case 1:
                oqbVar.X0();
                return;
            default:
                nz3 nz3Var = oqbVar.S1;
                if (oqbVar.isShowing()) {
                    nz3Var.d.requestFocus();
                    cm.H3(nz3Var.d);
                    return;
                }
                return;
        }
    }
}
