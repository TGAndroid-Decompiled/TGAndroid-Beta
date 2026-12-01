package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uu8 implements RequestDelegate {
    public final byte a;
    public final wu8 b;

    public uu8(wu8 wu8Var, byte b) {
        this.a = b;
        this.b = wu8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wu8 wu8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                wu8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new uu8(wu8Var, (byte) 1));
                return;
            default:
                wu8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
