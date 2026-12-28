package defpackage;

import android.os.HandlerThread;
public final class bz implements qnb {
    public final byte a;
    public final int b;

    public bz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(dz.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(dz.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
