package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jwc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final am7 c;

    public jwc(VoIPService voIPService, am7 am7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = am7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        am7 am7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(am7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(am7Var, tLObject, tL_error);
                return;
        }
    }
}
