package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class ox implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final ip6 b;

    public ox(qo6 qo6Var, ip6 ip6Var, byte b) {
        this.a = b;
        this.b = ip6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        ip6 ip6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = ip6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    ip6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = ip6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    ip6Var.a(j);
                    return;
                }
        }
    }
}
