package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
public final class k79 implements RequestDelegate {
    public final byte a;
    public final m79 b;

    public k79(m79 m79Var, byte b) {
        this.a = b;
        this.b = m79Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m79 m79Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                m79Var.c.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new k79(m79Var, (byte) 1));
                return;
            default:
                m79Var.c.getMessagesController().d3(true);
                return;
        }
    }
}
