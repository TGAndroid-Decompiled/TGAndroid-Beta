package defpackage;

import android.media.AudioManager;
import org.telegram.messenger.voip.VoIPService;
public final class cjf implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final AudioManager c;

    public cjf(VoIPService voIPService, AudioManager audioManager, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = audioManager;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AudioManager audioManager = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.Q(voIPService, audioManager);
                return;
            default:
                VoIPService.a0(voIPService, audioManager);
                return;
        }
    }
}
