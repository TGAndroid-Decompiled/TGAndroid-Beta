package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class qkc implements Runnable {
    public final byte a;
    public final VideoEncodingService b;

    public qkc(VideoEncodingService videoEncodingService, byte b) {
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
                qs6 qs6Var = MediaController.y().b0;
                if (qs6Var != null) {
                    videoEncodingService.a(qs6Var);
                    return;
                } else {
                    videoEncodingService.stopSelf();
                    return;
                }
        }
    }
}
