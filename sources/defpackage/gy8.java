package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gy8 implements RequestDelegate {
    public final byte a;
    public final iy8 b;

    public gy8(iy8 iy8Var, byte b) {
        this.a = b;
        this.b = iy8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iy8 iy8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                iy8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new gy8(iy8Var, (byte) 1));
                return;
            default:
                iy8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
