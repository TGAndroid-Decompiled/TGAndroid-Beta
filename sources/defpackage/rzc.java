package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rzc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final en7 c;

    public rzc(VoIPService voIPService, en7 en7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = en7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        en7 en7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(en7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(en7Var, tLObject, tL_error);
                return;
        }
    }
}
