package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
public final class msb implements Runnable {
    public final byte a;
    public final qsb b;

    public msb(qsb qsbVar, byte b) {
        this.a = b;
        this.b = qsbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qsb qsbVar = this.b;
        switch (b) {
            case 0:
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                tLMethod_messages_getWebPagePreview.message = qsbVar.S1.d.getText().toString();
                qsbVar.c2 = ConnectionsManager.getInstance(qsbVar.a).sendRequest(tLMethod_messages_getWebPagePreview, new aka(qsbVar, (byte) 12));
                return;
            case 1:
                qsbVar.Y0();
                return;
            default:
                v04 v04Var = qsbVar.S1;
                if (qsbVar.isShowing()) {
                    v04Var.d.requestFocus();
                    cn.I3(v04Var.d);
                    return;
                }
                return;
        }
    }
}
