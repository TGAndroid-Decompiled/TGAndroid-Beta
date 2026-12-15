package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class my implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final tt6 b;

    public my(ct6 ct6Var, tt6 tt6Var, byte b) {
        this.a = b;
        this.b = tt6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        tt6 tt6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = tt6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    tt6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = tt6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    tt6Var.a(j);
                    return;
                }
        }
    }
}
