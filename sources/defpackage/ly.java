package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class ly implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final vs6 b;

    public ly(es6 es6Var, vs6 vs6Var, byte b) {
        this.a = b;
        this.b = vs6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        vs6 vs6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = vs6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    vs6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = vs6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    vs6Var.a(j);
                    return;
                }
        }
    }
}
