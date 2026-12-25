package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
public final class ke3 implements RequestDelegate {
    public final byte a;
    public final ne3 b;

    public ke3(ne3 ne3Var, byte b) {
        this.a = b;
        this.b = ne3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ne3 ne3Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ne3Var.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new ke3(ne3Var, (byte) 1));
                return;
            default:
                ne3Var.getMessagesController().e3(true);
                return;
        }
    }
}
