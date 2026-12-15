package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bz8 implements RequestDelegate {
    public final byte a;
    public final dz8 b;

    public bz8(dz8 dz8Var, byte b) {
        this.a = b;
        this.b = dz8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dz8 dz8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                dz8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new bz8(dz8Var, (byte) 1));
                return;
            default:
                dz8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
