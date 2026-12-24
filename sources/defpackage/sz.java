package defpackage;

import android.os.HandlerThread;
public final class sz implements vzb {
    public final byte a;
    public final int b;

    public sz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(uz.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(uz.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
