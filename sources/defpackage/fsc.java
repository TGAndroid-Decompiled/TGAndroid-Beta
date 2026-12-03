package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class fsc implements Runnable {
    public final byte a;
    public final VoIPService b;

    public fsc(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override
    public final void run() {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.z(voIPService);
                return;
            case 1:
                voIPService.lambda$updateConnectionState$79();
                return;
            case 2:
                voIPService.lambda$updateConnectionState$80();
                return;
            case 3:
                VoIPService.r1(voIPService);
                return;
            case 4:
                voIPService.lambda$onConnectionStateChanged$114();
                return;
            default:
                VoIPService.m0(voIPService);
                return;
        }
    }
}
