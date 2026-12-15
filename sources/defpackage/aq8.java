package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class aq8 extends qp8 {
    public final TLRPC.Document b;
    public final Object c;

    public aq8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        xa7.J2(document);
        ImageReceiver imageReceiver = this.a;
        if (!xa7.v4(document) && !xa7.P4(document)) {
            z = false;
        } else {
            z = true;
        }
        xa7.M2(document, true);
        aqb f = is3.f(document, vxb.Wc, 1.0f, null);
        qt5 b = qt5.b(document);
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
