package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class suf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final jxb c;

    public suf(VoIPService voIPService, jxb jxbVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startScreenCapture$62(jxbVar);
                return;
            case 1:
                voIPService.lambda$startGroupCall$31(jxbVar);
                return;
            default:
                voIPService.lambda$startGroupCall$25(jxbVar);
                return;
        }
    }
}
