package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class luf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final g8d c;
    public final long d;

    public luf(VoIPService voIPService, g8d g8dVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = g8dVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        g8d g8dVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$41(g8dVar, j);
                return;
            default:
                voIPService.lambda$startConferenceGroupCall$49(g8dVar, j);
                return;
        }
    }
}
