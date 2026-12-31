package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class cvf implements Runnable {
    public final byte a;
    public final VoIPService b;

    public cvf(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override
    public final void run() {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.u(voIPService);
                return;
            case 1:
                VoIPService.g(voIPService);
                return;
            case 2:
                VoIPService.c1(voIPService);
                return;
            case 3:
                VoIPService.o1(voIPService);
                return;
            case 4:
                VoIPService.D0(voIPService);
                return;
            default:
                VoIPService.f0(voIPService);
                return;
        }
    }
}
