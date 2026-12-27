package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mse implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final at7 c;

    public mse(VoIPService voIPService, at7 at7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = at7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        at7 at7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(at7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(at7Var, tLObject, tL_error);
                return;
        }
    }
}
