package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class py implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final zo6 b;

    public py(ho6 ho6Var, zo6 zo6Var, byte b) {
        this.a = b;
        this.b = zo6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        zo6 zo6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = zo6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    zo6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = zo6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    zo6Var.a(j);
                    return;
                }
        }
    }
}
