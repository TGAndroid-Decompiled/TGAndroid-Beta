package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hs8 implements RequestDelegate {
    public final byte a;
    public final js8 b;

    public hs8(js8 js8Var, byte b) {
        this.a = b;
        this.b = js8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        js8 js8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                js8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new hs8(js8Var, (byte) 1));
                return;
            default:
                js8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
