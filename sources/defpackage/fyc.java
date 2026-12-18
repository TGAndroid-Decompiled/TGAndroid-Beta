package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class fyc implements Runnable {
    public final byte a;
    public final VideoEncodingService b;

    public fyc(VideoEncodingService videoEncodingService, byte b) {
        this.a = b;
        this.b = videoEncodingService;
    }

    @Override
    public final void run() {
        byte b = this.a;
        VideoEncodingService videoEncodingService = this.b;
        switch (b) {
            case 0:
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                videoEncodingService.b();
                return;
            default:
                VideoEncodingService videoEncodingService3 = VideoEncodingService.e;
                u07 u07Var = MediaController.x().e0;
                if (u07Var != null) {
                    videoEncodingService.a(u07Var);
                    return;
                } else {
                    videoEncodingService.stopSelf();
                    return;
                }
        }
    }
}
