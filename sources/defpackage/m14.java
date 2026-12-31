package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
public final class m14 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;

    public m14(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((w34) obj).N(false, z2, z);
                return;
            case 1:
                ((NativeInstance) obj).lambda$onNetworkStateUpdated$0(z2, z);
                return;
            case 2:
                ((VideoPlayerHolderBase) obj).lambda$setAudioEnabled$8(z2, z);
                return;
            case 3:
                ((VoIPService) obj).lambda$createGroupInstance$76(z2, z);
                return;
            case 4:
                VoipAudioManager.lambda$isBluetoothAndSpeakerOnAsync$3((rjf) obj, z2, z);
                return;
            default:
                ((k49) ((txf) obj).c).z0(z2, z);
                return;
        }
    }
}
