package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class na3 implements RequestDelegate {
    public final byte a;
    public final qa3 b;

    public na3(qa3 qa3Var, byte b) {
        this.a = b;
        this.b = qa3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qa3 qa3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                qa3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new na3(qa3Var, (byte) 1));
                return;
            default:
                qa3Var.getMessagesController().a3(true);
                return;
        }
    }
}
