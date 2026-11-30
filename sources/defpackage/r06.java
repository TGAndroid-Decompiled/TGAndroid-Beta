package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class r06 extends r7b {
    public final b16 A0;

    public r06(b16 b16Var, Context context, PointF pointF, float f, float f2, jqa jqaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, jqaVar, document, obj);
        this.A0 = b16Var;
    }

    @Override
    public final void q(p59 p59Var) {
        PhotoViewer photoViewer = ((pf8) this.A0).j2;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar == null) {
            return;
        }
        long S = jjcVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        p59Var.P(S - j2);
    }
}
