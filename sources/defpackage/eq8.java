package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class eq8 extends up8 {
    public final TLRPC.Document b;
    public final Object c;

    public eq8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        bb7.J2(document);
        ImageReceiver imageReceiver = this.a;
        if (!bb7.v4(document) && !bb7.P4(document)) {
            z = false;
        } else {
            z = true;
        }
        bb7.M2(document, true);
        lqb f = ls3.f(document, eyb.Wc, 1.0f, null);
        tt5 b = tt5.b(document);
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
