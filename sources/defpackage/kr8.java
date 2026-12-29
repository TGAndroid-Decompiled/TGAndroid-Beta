package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kr8 extends dr8 {
    public final TLRPC.MessageMedia b;

    public kr8(TLRPC.MessageMedia messageMedia) {
        this.b = messageMedia;
        this.a.o0(nm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        k3c k3cVar = messageMedia.geo;
        if (k3cVar == null) {
            imageReceiver.f();
            return;
        }
        int min = Math.min(2, (int) Math.ceil(nm.p));
        int i = wyf.i;
        imageReceiver.Y(au5.p(wyf.a(k3cVar.lat, k3cVar._long, k3cVar.access_hash, 38, 38, 13, min)), null, null, null, null, null, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
