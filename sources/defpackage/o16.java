package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class o16 extends t8b {
    public final y16 A0;

    public o16(y16 y16Var, Context context, PointF pointF, float f, float f2, mra mraVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, mraVar, document, obj);
        this.A0 = y16Var;
    }

    @Override
    public final void q(o69 o69Var) {
        PhotoViewer photoViewer = ((qg8) this.A0).j2;
        lkc lkcVar = photoViewer.G2;
        if (lkcVar == null) {
            return;
        }
        long S = lkcVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        o69Var.P(S - j2);
    }
}
