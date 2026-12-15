package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gwc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final zl7 c;

    public gwc(VoIPService voIPService, zl7 zl7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = zl7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zl7 zl7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(zl7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(zl7Var, tLObject, tL_error);
                return;
        }
    }
}
