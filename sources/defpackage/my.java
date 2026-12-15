package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class my implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final vt6 b;

    public my(et6 et6Var, vt6 vt6Var, byte b) {
        this.a = b;
        this.b = vt6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        vt6 vt6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = vt6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    vt6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = vt6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    vt6Var.a(j);
                    return;
                }
        }
    }
}
