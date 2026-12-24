package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class dzc implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final int c;

    public dzc(VoIPService voIPService, int i, byte b) {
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
                VoIPService.Y0(voIPService, i);
                return;
            case 1:
                VoIPService.b0(voIPService, i);
                return;
            case 2:
                VoIPService.U0(voIPService, i);
                return;
            case 3:
                VoIPService.z(voIPService, i);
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
