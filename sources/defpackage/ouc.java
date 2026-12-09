package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ouc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final ml7 c;

    public ouc(VoIPService voIPService, ml7 ml7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = ml7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ml7 ml7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(ml7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(ml7Var, tLObject, tL_error);
                return;
        }
    }
}
