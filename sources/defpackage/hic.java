package defpackage;

import org.telegram.messenger.video.VideoPlayerRewinder;
public final class hic implements Runnable {
    public final byte a;
    public final VideoPlayerRewinder b;

    public hic(VideoPlayerRewinder videoPlayerRewinder, byte b) {
        this.a = b;
        this.b = videoPlayerRewinder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        VideoPlayerRewinder videoPlayerRewinder = this.b;
        switch (b) {
            case 0:
                VideoPlayerRewinder.a(videoPlayerRewinder);
                return;
            default:
                VideoPlayerRewinder.b(videoPlayerRewinder);
                return;
        }
    }
}
