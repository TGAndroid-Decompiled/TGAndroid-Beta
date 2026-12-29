package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
public final class az implements MediaCodec.OnFrameRenderedListener {
    public final byte a;
    public final cv6 b;

    public az(lu6 lu6Var, cv6 cv6Var, byte b) {
        this.a = b;
        this.b = cv6Var;
    }

    @Override
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        cv6 cv6Var = this.b;
        switch (b) {
            case 0:
                Handler handler = cv6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    cv6Var.a(j);
                    return;
                }
            default:
                Handler handler2 = cv6Var.a;
                if (Build.VERSION.SDK_INT < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    return;
                } else {
                    cv6Var.a(j);
                    return;
                }
        }
    }
}
