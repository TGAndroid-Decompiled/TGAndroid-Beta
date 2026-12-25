package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
public final class m69 implements RequestDelegate {
    public final byte a;
    public final o69 b;

    public m69(o69 o69Var, byte b) {
        this.a = b;
        this.b = o69Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o69 o69Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                o69Var.c.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new m69(o69Var, (byte) 1));
                return;
            default:
                o69Var.c.getMessagesController().e3(true);
                return;
        }
    }
}
