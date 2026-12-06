package defpackage;

import android.os.HandlerThread;
public final class iy implements dnb {
    public final byte a;
    public final int b;

    public iy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(ky.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(ky.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
