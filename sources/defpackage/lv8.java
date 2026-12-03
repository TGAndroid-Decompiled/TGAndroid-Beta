package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lv8 implements RequestDelegate {
    public final byte a;
    public final nv8 b;

    public lv8(nv8 nv8Var, byte b) {
        this.a = b;
        this.b = nv8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nv8 nv8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                nv8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new lv8(nv8Var, (byte) 1));
                return;
            default:
                nv8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
