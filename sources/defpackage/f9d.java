package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f9d implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final et7 c;

    public f9d(VoIPService voIPService, et7 et7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = et7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        et7 et7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(et7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(et7Var, tLObject, tL_error);
                return;
        }
    }
}
