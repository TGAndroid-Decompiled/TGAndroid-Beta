package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class nr8 extends dr8 {
    public final TLRPC.Document b;
    public final Object c;

    public nr8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        dc7.T2(document);
        ImageReceiver imageReceiver = this.a;
        if (!dc7.H4(document) && !dc7.b5(document)) {
            z = false;
        } else {
            z = true;
        }
        dc7.W2(document, true);
        tqb f = bt3.f(document, yle.Wc, 1.0f, null);
        au5 b = au5.b(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.a0(b, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
