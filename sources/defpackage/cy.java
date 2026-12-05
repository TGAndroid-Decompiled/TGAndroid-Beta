package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class cy implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final lr6 b;

    public cy(uq6 uq6Var, lr6 lr6Var, byte b) {
        this.a = b;
        this.b = lr6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        lr6 lr6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = lr6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    lr6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = lr6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    lr6Var.a(j);
                    return;
                }
        }
    }
}
