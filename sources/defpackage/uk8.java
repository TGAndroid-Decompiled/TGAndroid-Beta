package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uk8 extends kk8 {
    public final TLRPC.Document b;
    public final Object c;

    public uk8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        a77.H2(document);
        ImageReceiver imageReceiver = this.a;
        if (!a77.t4(document) && !a77.M4(document)) {
            z = false;
        } else {
            z = true;
        }
        a77.K2(document, true);
        dkb f = yp3.f(document, xrb.cd, 1.0f, null);
        mp5 b = mp5.b(document);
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
