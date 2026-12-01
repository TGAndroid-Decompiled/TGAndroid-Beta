package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class o16 extends x8b {
    public final y16 A0;

    public o16(y16 y16Var, Context context, PointF pointF, float f, float f2, qra qraVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, qraVar, document, obj);
        this.A0 = y16Var;
    }

    @Override
    public final void q(t69 t69Var) {
        PhotoViewer photoViewer = ((ug8) this.A0).j2;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null) {
            return;
        }
        long S = rkcVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        t69Var.P(S - j2);
    }
}
