package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t7d implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final qs7 c;

    public t7d(VoIPService voIPService, qs7 qs7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = qs7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qs7 qs7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(qs7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(qs7Var, tLObject, tL_error);
                return;
        }
    }
}
