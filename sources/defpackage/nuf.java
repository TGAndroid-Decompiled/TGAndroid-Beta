package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class nuf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final xyb c;

    public nuf(VoIPService voIPService, xyb xybVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = xybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xyb xybVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$40(xybVar);
                return;
            default:
                voIPService.lambda$startGroupCall$29(xybVar);
                return;
        }
    }
}
