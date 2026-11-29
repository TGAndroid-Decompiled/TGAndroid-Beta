package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class j06 extends s6b {
    public final t06 A0;

    public j06(t06 t06Var, Context context, PointF pointF, float f, float f2, kpa kpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, kpaVar, document, obj);
        this.A0 = t06Var;
    }

    @Override
    public final void q(q49 q49Var) {
        PhotoViewer photoViewer = ((re8) this.A0).j2;
        mic micVar = photoViewer.G2;
        if (micVar == null) {
            return;
        }
        long S = micVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        q49Var.P(S - j2);
    }
}
