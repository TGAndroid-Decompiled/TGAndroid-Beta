package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ez8 implements RequestDelegate {
    public final byte a;
    public final gz8 b;

    public ez8(gz8 gz8Var, byte b) {
        this.a = b;
        this.b = gz8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gz8 gz8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                gz8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ez8(gz8Var, (byte) 1));
                return;
            default:
                gz8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
