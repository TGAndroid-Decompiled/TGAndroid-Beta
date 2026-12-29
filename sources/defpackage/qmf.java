package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class qmf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final y1d c;
    public final long d;

    public qmf(VoIPService voIPService, y1d y1dVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = y1dVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        y1d y1dVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$49(y1dVar, j);
                return;
            default:
                voIPService.lambda$startConferenceGroupCall$41(y1dVar, j);
                return;
        }
    }
}
