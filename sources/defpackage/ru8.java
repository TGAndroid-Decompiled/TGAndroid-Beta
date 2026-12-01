package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ru8 implements RequestDelegate {
    public final byte a;
    public final tu8 b;

    public ru8(tu8 tu8Var, byte b) {
        this.a = b;
        this.b = tu8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tu8 tu8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                tu8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ru8(tu8Var, (byte) 1));
                return;
            default:
                tu8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
