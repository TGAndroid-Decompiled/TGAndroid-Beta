package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fy8 extends vx8 {
    public final TLRPC.Document b;
    public final Object c;

    public fy8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        vh7.R2(document);
        ImageReceiver imageReceiver = this.a;
        if (!vh7.F4(document) && !vh7.Z4(document)) {
            z = false;
        } else {
            z = true;
        }
        vh7.U2(document, true);
        j0c f = bw3.f(document, ord.Wc, 1.0f, null);
        oz5 b = oz5.b(document);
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
