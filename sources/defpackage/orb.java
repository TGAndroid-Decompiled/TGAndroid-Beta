package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
public final class orb implements Runnable {
    public final byte a;
    public final srb b;

    public orb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                tLMethod_messages_getWebPagePreview.message = srbVar.S1.d.getText().toString();
                srbVar.c2 = ConnectionsManager.getInstance(srbVar.a).sendRequest(tLMethod_messages_getWebPagePreview, new aja(srbVar, (byte) 12));
                return;
            case 1:
                srbVar.Y0();
                return;
            default:
                t04 t04Var = srbVar.S1;
                if (srbVar.isShowing()) {
                    t04Var.d.requestFocus();
                    cn.I3(t04Var.d);
                    return;
                }
                return;
        }
    }
}
