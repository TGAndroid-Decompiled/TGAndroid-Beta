package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class poc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final rg7 c;

    public poc(VoIPService voIPService, rg7 rg7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = rg7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rg7 rg7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(rg7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(rg7Var, tLObject, tL_error);
                return;
        }
    }
}
