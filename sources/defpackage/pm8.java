package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pm8 extends fm8 {
    public final TLRPC.Document b;
    public final Object c;

    public pm8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        t87.H2(document);
        ImageReceiver imageReceiver = this.a;
        if (!t87.t4(document) && !t87.M4(document)) {
            z = false;
        } else {
            z = true;
        }
        t87.K2(document, true);
        cmb f = mr3.f(document, xtb.cd, 1.0f, null);
        dr5 b = dr5.b(document);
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
