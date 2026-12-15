package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cc3 implements RequestDelegate {
    public final byte a;
    public final fc3 b;

    public cc3(fc3 fc3Var, byte b) {
        this.a = b;
        this.b = fc3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fc3 fc3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                fc3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new cc3(fc3Var, (byte) 1));
                return;
            default:
                fc3Var.getMessagesController().a3(true);
                return;
        }
    }
}
