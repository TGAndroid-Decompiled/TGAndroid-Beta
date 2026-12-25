package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kx8 extends ax8 {
    public final TLRPC.Document b;
    public final Object c;

    public kx8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        qh7.R2(document);
        ImageReceiver imageReceiver = this.a;
        if (!qh7.F4(document) && !qh7.Z4(document)) {
            z = false;
        } else {
            z = true;
        }
        qh7.U2(document, true);
        jzb f = fw3.f(document, d7c.Wc, 1.0f, null);
        tz5 b = tz5.b(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.b0(b, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
