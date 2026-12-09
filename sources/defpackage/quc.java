package defpackage;

import android.media.AudioManager;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
public final class quc implements Runnable {
    public final byte a;
    public final AudioManager b;

    public quc(AudioManager audioManager, byte b) {
        this.a = b;
        this.b = audioManager;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AudioManager audioManager = this.b;
        switch (b) {
            case 0:
                VoIPService.lambda$onDestroy$95(audioManager);
                return;
            default:
                VoipAudioManager.a(audioManager);
                return;
        }
    }
}
