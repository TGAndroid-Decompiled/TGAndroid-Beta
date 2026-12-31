package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class quf implements RequestDelegate {
    public final byte a;
    public final VoIPService b;

    public quf(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$7(tLObject, jxbVar);
                return;
            case 1:
                voIPService.lambda$declineIncomingCall$102(tLObject, jxbVar);
                return;
            case 2:
                voIPService.lambda$processAcceptedCall$23(tLObject, jxbVar);
                return;
            case 3:
                voIPService.lambda$acceptIncomingCall$99(tLObject, jxbVar);
                return;
            case 4:
                voIPService.lambda$startGroupCheckShortpoll$65(tLObject, jxbVar);
                return;
            case 5:
                voIPService.lambda$startGroupCall$26(tLObject, jxbVar);
                return;
            case 6:
                voIPService.lambda$stopScreenCapture$15(tLObject, jxbVar);
                return;
            case 7:
                voIPService.lambda$hangUp$4(tLObject, jxbVar);
                return;
            default:
                voIPService.lambda$hangUp$5(tLObject, jxbVar);
                return;
        }
    }
}
