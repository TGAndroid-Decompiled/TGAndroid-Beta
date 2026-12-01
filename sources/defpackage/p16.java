package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class p16 extends w8b {
    public final z16 A0;

    public p16(z16 z16Var, Context context, PointF pointF, float f, float f2, pra praVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, praVar, document, obj);
        this.A0 = z16Var;
    }

    @Override
    public final void q(r69 r69Var) {
        PhotoViewer photoViewer = ((tg8) this.A0).j2;
        okc okcVar = photoViewer.G2;
        if (okcVar == null) {
            return;
        }
        long S = okcVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        r69Var.P(S - j2);
    }
}
