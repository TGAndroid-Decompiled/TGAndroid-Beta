package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class nx implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final fq6 b;

    public nx(op6 op6Var, fq6 fq6Var, byte b) {
        this.a = b;
        this.b = fq6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        fq6 fq6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = fq6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    fq6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = fq6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    fq6Var.a(j);
                    return;
                }
        }
    }
}
