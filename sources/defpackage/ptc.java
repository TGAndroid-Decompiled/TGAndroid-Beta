package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ptc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final ak7 c;

    public ptc(VoIPService voIPService, ak7 ak7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = ak7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ak7 ak7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(ak7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(ak7Var, tLObject, tL_error);
                return;
        }
    }
}
