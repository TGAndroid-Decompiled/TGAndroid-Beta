package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rs8 implements RequestDelegate {
    public final byte a;
    public final ts8 b;

    public rs8(ts8 ts8Var, byte b) {
        this.a = b;
        this.b = ts8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ts8 ts8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ts8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new rs8(ts8Var, (byte) 1));
                return;
            default:
                ts8Var.c.getMessagesController().b3(true);
                return;
        }
    }
}
