package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class asc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final pj7 c;

    public asc(VoIPService voIPService, pj7 pj7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = pj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pj7 pj7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(pj7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(pj7Var, tLObject, tL_error);
                return;
        }
    }
}
