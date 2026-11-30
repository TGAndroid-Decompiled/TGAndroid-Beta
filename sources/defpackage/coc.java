package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class coc implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final int c;

    public coc(VoIPService voIPService, int i, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.Z0(voIPService, i);
                return;
            case 1:
                VoIPService.a0(voIPService, i);
                return;
            case 2:
                VoIPService.V0(voIPService, i);
                return;
            case 3:
                VoIPService.y(voIPService, i);
                return;
            case 4:
                VoIPService.d(voIPService, i);
                return;
            default:
                VoIPService.v1(voIPService, i);
                return;
        }
    }
}
