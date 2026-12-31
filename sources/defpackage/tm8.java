package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class tm8 extends jm8 {
    public final TLRPC.Document b;
    public final Object c;

    public tm8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        z77.T2(document);
        ImageReceiver imageReceiver = this.a;
        if (!z77.H4(document) && !z77.b5(document)) {
            z = false;
        } else {
            z = true;
        }
        z77.W2(document, true);
        ijb f = lr3.f(document, ave.Wc, 1.0f, null);
        tq5 c = tq5.c(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.a0(c, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
