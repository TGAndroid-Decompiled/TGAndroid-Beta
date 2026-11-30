package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q93 implements RequestDelegate {
    public final byte a;
    public final t93 b;

    public q93(t93 t93Var, byte b) {
        this.a = b;
        this.b = t93Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        t93 t93Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                t93Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new q93(t93Var, (byte) 1));
                return;
            default:
                t93Var.getMessagesController().a3(true);
                return;
        }
    }
}
