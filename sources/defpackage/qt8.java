package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qt8 implements RequestDelegate {
    public final byte a;
    public final st8 b;

    public qt8(st8 st8Var, byte b) {
        this.a = b;
        this.b = st8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        st8 st8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                st8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new qt8(st8Var, (byte) 1));
                return;
            default:
                st8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
