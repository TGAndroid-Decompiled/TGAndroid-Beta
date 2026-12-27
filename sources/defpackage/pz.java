package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class pz implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final t07 b;

    public pz(c07 c07Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = t07Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        t07 t07Var = this.b;
        switch (b) {
            case 0:
                Handler handler = t07Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    t07Var.a(j);
                    return;
                }
            default:
                Handler handler2 = t07Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    t07Var.a(j);
                    return;
                }
        }
    }
}
