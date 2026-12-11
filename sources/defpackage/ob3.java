package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ob3 implements RequestDelegate {
    public final byte a;
    public final rb3 b;

    public ob3(rb3 rb3Var, byte b) {
        this.a = b;
        this.b = rb3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rb3 rb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                rb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ob3(rb3Var, (byte) 1));
                return;
            default:
                rb3Var.getMessagesController().a3(true);
                return;
        }
    }
}
