package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
public final class rkb implements Runnable {
    public final byte a;
    public final vkb b;

    public rkb(vkb vkbVar, byte b) {
        this.a = b;
        this.b = vkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vkb vkbVar = this.b;
        switch (b) {
            case 0:
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                tLMethod_messages_getWebPagePreview.message = vkbVar.P1.d.getText().toString();
                vkbVar.Z1 = ConnectionsManager.getInstance(vkbVar.a).sendRequest(tLMethod_messages_getWebPagePreview, new mca(vkbVar, (byte) 12));
                return;
            case 1:
                vkbVar.Y0();
                return;
            default:
                bx3 bx3Var = vkbVar.P1;
                if (vkbVar.isShowing()) {
                    bx3Var.d.requestFocus();
                    bm.I3(bx3Var.d);
                    return;
                }
                return;
        }
    }
}
