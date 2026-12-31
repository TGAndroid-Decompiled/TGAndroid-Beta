package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class fmf implements Runnable {
    public final byte a;
    public final VideoEncodingService b;

    public fmf(VideoEncodingService videoEncodingService, byte b) {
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
                is6 is6Var = MediaController.x().e0;
                if (is6Var != null) {
                    videoEncodingService.a(is6Var);
                    return;
                } else {
                    videoEncodingService.stopSelf();
                    return;
                }
        }
    }
}
