package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class umf implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final cn7 c;

    public umf(VoIPService voIPService, cn7 cn7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = cn7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cn7 cn7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(cn7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(cn7Var, tLObject, tL_error);
                return;
        }
    }
}
