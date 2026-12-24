package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.e;
public final class lpa implements Runnable {
    public final byte a;
    public final eqa b;
    public final TLRPC.TL_error c;
    public final e d;
    public final TLMethod_messages_editMessage e;

    public lpa(eqa eqaVar, TLRPC.TL_error tL_error, e eVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_messages_editMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                el.c0(eqaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                return;
            default:
                el.c0(eqaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                return;
        }
    }
}
