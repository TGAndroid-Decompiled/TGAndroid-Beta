package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class lif implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final d1c c;

    public lif(VoIPService voIPService, d1c d1cVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = d1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d1c d1cVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startGroupCall$29(d1cVar);
                return;
            default:
                voIPService.lambda$startConferenceGroupCall$40(d1cVar);
                return;
        }
    }
}
