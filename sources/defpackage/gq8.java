package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class gq8 extends wp8 {
    public final TLRPC.Document b;
    public final Object c;

    public gq8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        db7.J2(document);
        ImageReceiver imageReceiver = this.a;
        if (!db7.v4(document) && !db7.P4(document)) {
            z = false;
        } else {
            z = true;
        }
        db7.M2(document, true);
        nqb f = ls3.f(document, gyb.Wc, 1.0f, null);
        vt5 b = vt5.b(document);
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
