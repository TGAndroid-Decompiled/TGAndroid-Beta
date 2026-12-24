package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ky8 extends ay8 {
    public final TLRPC.Document b;
    public final Object c;

    public ky8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        fi7.R2(document);
        ImageReceiver imageReceiver = this.a;
        if (!fi7.F4(document) && !fi7.Z4(document)) {
            z = false;
        } else {
            z = true;
        }
        fi7.U2(document, true);
        q0c f = hw3.f(document, l8c.Wc, 1.0f, null);
        xz5 b = xz5.b(document);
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
