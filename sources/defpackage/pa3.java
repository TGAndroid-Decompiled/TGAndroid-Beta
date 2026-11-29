package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pa3 implements RequestDelegate {
    public final byte a;
    public final sa3 b;

    public pa3(sa3 sa3Var, byte b) {
        this.a = b;
        this.b = sa3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sa3 sa3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                sa3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new pa3(sa3Var, (byte) 1));
                return;
            default:
                sa3Var.getMessagesController().b3(true);
                return;
        }
    }
}
