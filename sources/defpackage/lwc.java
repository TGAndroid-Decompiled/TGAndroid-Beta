package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lwc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final cm7 c;

    public lwc(VoIPService voIPService, cm7 cm7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = cm7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cm7 cm7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(cm7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(cm7Var, tLObject, tL_error);
                return;
        }
    }
}
