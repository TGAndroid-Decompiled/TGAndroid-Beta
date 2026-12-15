package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class c56 extends wdb {
    public final m56 A0;

    public c56(m56 m56Var, Context context, PointF pointF, float f, float f2, kwa kwaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, kwaVar, document, obj);
        this.A0 = m56Var;
    }

    @Override
    public final void q(gb9 gb9Var) {
        PhotoViewer photoViewer = ((bl8) this.A0).U1;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar == null) {
            return;
        }
        long S = xpcVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        gb9Var.Q(S - j2);
    }
}
