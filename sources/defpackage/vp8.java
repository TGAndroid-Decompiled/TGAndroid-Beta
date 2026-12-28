package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vp8 extends lp8 {
    public final TLRPC.Document b;
    public final Object c;

    public vp8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        xa7.S2(document);
        ImageReceiver imageReceiver = this.a;
        if (!xa7.G4(document) && !xa7.a5(document)) {
            z = false;
        } else {
            z = true;
        }
        xa7.V2(document, true);
        lob f = at3.f(document, aje.Wc, 1.0f, null);
        yt5 b = yt5.b(document);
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
