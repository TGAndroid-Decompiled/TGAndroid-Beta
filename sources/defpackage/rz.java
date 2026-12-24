package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class rz implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final b17 b;

    public rz(k07 k07Var, b17 b17Var, byte b) {
        this.a = b;
        this.b = b17Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        b17 b17Var = this.b;
        switch (b) {
            case 0:
                Handler handler = b17Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    b17Var.a(j);
                    return;
                }
            default:
                Handler handler2 = b17Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    b17Var.a(j);
                    return;
                }
        }
    }
}
