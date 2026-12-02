package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gb3 implements RequestDelegate {
    public final byte a;
    public final jb3 b;

    public gb3(jb3 jb3Var, byte b) {
        this.a = b;
        this.b = jb3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jb3 jb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                jb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new gb3(jb3Var, (byte) 1));
                return;
            default:
                jb3Var.getMessagesController().Z2(true);
                return;
        }
    }
}
