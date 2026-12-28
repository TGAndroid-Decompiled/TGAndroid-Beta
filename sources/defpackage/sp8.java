package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class sp8 extends lp8 {
    public final TLRPC.MessageMedia b;

    public sp8(TLRPC.MessageMedia messageMedia) {
        this.b = messageMedia;
        this.a.o0(nm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        t0c t0cVar = messageMedia.geo;
        if (t0cVar == null) {
            imageReceiver.f();
            return;
        }
        int min = Math.min(2, (int) Math.ceil(nm.p));
        int i = zuf.i;
        imageReceiver.Y(yt5.p(zuf.a(t0cVar.lat, t0cVar._long, t0cVar.access_hash, 38, 38, 13, min)), null, null, null, null, null, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
