package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
public final class t09 implements RequestDelegate {
    public final byte a;
    public final v09 b;

    public t09(v09 v09Var, byte b) {
        this.a = b;
        this.b = v09Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        v09 v09Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                v09Var.c.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new t09(v09Var, (byte) 1));
                return;
            default:
                v09Var.c.getMessagesController().b3(true);
                return;
        }
    }
}
