package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lb3 implements RequestDelegate {
    public final byte a;
    public final ob3 b;

    public lb3(ob3 ob3Var, byte b) {
        this.a = b;
        this.b = ob3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ob3 ob3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ob3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new lb3(ob3Var, (byte) 1));
                return;
            default:
                ob3Var.getMessagesController().a3(true);
                return;
        }
    }
}
