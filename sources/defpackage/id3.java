package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class id3 implements RequestDelegate {
    public final byte a;
    public final ld3 b;

    public id3(ld3 ld3Var, byte b) {
        this.a = b;
        this.b = ld3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ld3 ld3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ld3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new id3(ld3Var, (byte) 1));
                return;
            default:
                ld3Var.getMessagesController().a3(true);
                return;
        }
    }
}
