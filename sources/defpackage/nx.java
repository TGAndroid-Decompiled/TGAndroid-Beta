package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class nx implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final gq6 b;

    public nx(pp6 pp6Var, gq6 gq6Var, byte b) {
        this.a = b;
        this.b = gq6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        gq6 gq6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = gq6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    gq6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = gq6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    gq6Var.a(j);
                    return;
                }
        }
    }
}
