package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class b46 extends dcb {
    public final l46 A0;

    public b46(l46 l46Var, Context context, PointF pointF, float f, float f2, wua wuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, wuaVar, document, obj);
        this.A0 = l46Var;
    }

    @Override
    public final void q(z99 z99Var) {
        PhotoViewer photoViewer = ((vj8) this.A0).T1;
        tnc tncVar = photoViewer.G2;
        if (tncVar == null) {
            return;
        }
        long S = tncVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        z99Var.Q(S - j2);
    }
}
