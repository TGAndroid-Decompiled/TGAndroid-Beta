package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
public final class me3 implements RequestDelegate {
    public final byte a;
    public final pe3 b;

    public me3(pe3 pe3Var, byte b) {
        this.a = b;
        this.b = pe3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pe3 pe3Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                pe3Var.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new me3(pe3Var, (byte) 1));
                return;
            default:
                pe3Var.getMessagesController().d3(true);
                return;
        }
    }
}
