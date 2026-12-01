package defpackage;

import android.media.AudioRecord;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class jq6 implements Runnable {
    public final byte a;
    public final MediaController b;
    public final boolean c;

    public jq6(MediaController mediaController, boolean z, byte b) {
        this.a = b;
        this.b = mediaController;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        MediaController mediaController = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                aq3 aq3Var = mediaController.N1;
                if (mediaController.g1 != null && mediaController.k1 != null) {
                    boolean z2 = mediaController.e1;
                    mediaController.e1 = !z2;
                    if (!z2) {
                        AudioRecord audioRecord = mediaController.f1;
                        if (audioRecord != null) {
                            mediaController.C1 = (byte) 4;
                            audioRecord.stop();
                            mediaController.f1.release();
                            mediaController.f1 = null;
                            aq3Var.c(new jq6(mediaController, z, (byte) 1));
                            return;
                        }
                        return;
                    }
                    aq3Var.a(mediaController.P1);
                    aq3Var.c(new iq6(mediaController, (byte) 5));
                    return;
                }
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController.P(z);
                return;
        }
    }
}
