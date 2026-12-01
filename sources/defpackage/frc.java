package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class frc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final vi7 c;

    public frc(VoIPService voIPService, vi7 vi7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = vi7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vi7 vi7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(vi7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(vi7Var, tLObject, tL_error);
                return;
        }
    }
}
