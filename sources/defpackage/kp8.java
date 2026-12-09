package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kp8 extends ap8 {
    public final TLRPC.Document b;
    public final Object c;

    public kp8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        pa7.I2(document);
        ImageReceiver imageReceiver = this.a;
        if (!pa7.u4(document) && !pa7.N4(document)) {
            z = false;
        } else {
            z = true;
        }
        pa7.L2(document, true);
        tob f = vr3.f(document, nwb.cd, 1.0f, null);
        ws5 b = ws5.b(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.c0(b, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
