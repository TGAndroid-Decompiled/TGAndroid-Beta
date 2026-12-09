package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qb3 implements RequestDelegate {
    public final byte a;
    public final tb3 b;

    public qb3(tb3 tb3Var, byte b) {
        this.a = b;
        this.b = tb3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tb3 tb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                tb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new qb3(tb3Var, (byte) 1));
                return;
            default:
                tb3Var.getMessagesController().a3(true);
                return;
        }
    }
}
