package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kv8 implements RequestDelegate {
    public final byte a;
    public final mv8 b;

    public kv8(mv8 mv8Var, byte b) {
        this.a = b;
        this.b = mv8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mv8 mv8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                mv8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new kv8(mv8Var, (byte) 1));
                return;
            default:
                mv8Var.c.getMessagesController().Z2(true);
                return;
        }
    }
}
