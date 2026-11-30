package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t93 implements RequestDelegate {
    public final byte a;
    public final w93 b;

    public t93(w93 w93Var, byte b) {
        this.a = b;
        this.b = w93Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w93 w93Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                w93Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new t93(w93Var, (byte) 1));
                return;
            default:
                w93Var.getMessagesController().a3(true);
                return;
        }
    }
}
