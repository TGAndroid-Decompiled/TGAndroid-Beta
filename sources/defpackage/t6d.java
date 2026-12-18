package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t6d implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final sr7 c;

    public t6d(VoIPService voIPService, sr7 sr7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = sr7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sr7 sr7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(sr7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(sr7Var, tLObject, tL_error);
                return;
        }
    }
}
