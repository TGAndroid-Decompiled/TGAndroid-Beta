package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
public final class qm8 extends jm8 {
    public final mfc b;

    public qm8(mfc mfcVar) {
        this.b = mfcVar;
        this.a.o0(pm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        lyb lybVar = mfcVar.geo;
        if (lybVar == null) {
            imageReceiver.f();
            return;
        }
        int min = Math.min(2, (int) Math.ceil(pm.p));
        int i = o6g.i;
        imageReceiver.Y(tq5.p(o6g.a(lybVar.lat, lybVar._long, lybVar.access_hash, 38, 38, 13, min)), null, null, null, null, null, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
