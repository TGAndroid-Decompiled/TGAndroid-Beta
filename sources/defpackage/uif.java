package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class uif implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final ezc c;
    public final long d;

    public uif(VoIPService voIPService, ezc ezcVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = ezcVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ezc ezcVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$49(ezcVar, j);
                return;
            default:
                voIPService.lambda$startConferenceGroupCall$41(ezcVar, j);
                return;
        }
    }
}
