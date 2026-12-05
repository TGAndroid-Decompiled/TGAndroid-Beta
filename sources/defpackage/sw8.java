package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sw8 implements RequestDelegate {
    public final byte a;
    public final uw8 b;

    public sw8(uw8 uw8Var, byte b) {
        this.a = b;
        this.b = uw8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uw8 uw8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                uw8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new sw8(uw8Var, (byte) 1));
                return;
            default:
                uw8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
