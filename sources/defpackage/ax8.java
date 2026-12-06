package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ax8 implements RequestDelegate {
    public final byte a;
    public final cx8 b;

    public ax8(cx8 cx8Var, byte b) {
        this.a = b;
        this.b = cx8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cx8 cx8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                cx8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ax8(cx8Var, (byte) 1));
                return;
            default:
                cx8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
