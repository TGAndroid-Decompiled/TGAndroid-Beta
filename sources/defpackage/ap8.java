package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ap8 extends qo8 {
    public final TLRPC.Document b;
    public final Object c;

    public ap8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        ca7.I2(document);
        ImageReceiver imageReceiver = this.a;
        if (!ca7.u4(document) && !ca7.N4(document)) {
            z = false;
        } else {
            z = true;
        }
        ca7.L2(document, true);
        pob f = ur3.f(document, jwb.cd, 1.0f, null);
        vs5 b = vs5.b(document);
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
