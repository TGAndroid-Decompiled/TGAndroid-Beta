package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
public final class puf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final TLObject c;
    public final jxb d;

    public puf(jxb jxbVar, VoIPService voIPService, TLObject tLObject) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.c = tLObject;
        this.d = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        jxb jxbVar = this.d;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$acceptIncomingCall$98(jxbVar, tLObject);
                return;
            case 1:
                voIPService.lambda$startGroupCheckShortpoll$64(tLObject, jxbVar);
                return;
            default:
                voIPService.lambda$processAcceptedCall$22(jxbVar, tLObject);
                return;
        }
    }

    public puf(VoIPService voIPService, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = voIPService;
        this.d = jxbVar;
        this.c = tLObject;
    }
}
