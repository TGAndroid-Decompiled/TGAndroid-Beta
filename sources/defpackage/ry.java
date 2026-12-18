package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class ry implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final qz6 b;

    public ry(zy6 zy6Var, qz6 qz6Var, byte b) {
        this.a = b;
        this.b = qz6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        qz6 qz6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = qz6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    qz6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = qz6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    qz6Var.a(j);
                    return;
                }
        }
    }
}
