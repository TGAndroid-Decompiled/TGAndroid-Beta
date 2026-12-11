package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fuc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final zk7 c;

    public fuc(VoIPService voIPService, zk7 zk7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = zk7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zk7 zk7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(zk7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(zk7Var, tLObject, tL_error);
                return;
        }
    }
}
