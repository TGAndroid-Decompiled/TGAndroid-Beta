package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class ay implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final yq6 b;

    public ay(hq6 hq6Var, yq6 yq6Var, byte b) {
        this.a = b;
        this.b = yq6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        yq6 yq6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = yq6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    yq6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = yq6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    yq6Var.a(j);
                    return;
                }
        }
    }
}
