package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class hmf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final u3c c;

    public hmf(VoIPService voIPService, u3c u3cVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = u3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u3c u3cVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startGroupCall$29(u3cVar);
                return;
            default:
                voIPService.lambda$startConferenceGroupCall$40(u3cVar);
                return;
        }
    }
}
