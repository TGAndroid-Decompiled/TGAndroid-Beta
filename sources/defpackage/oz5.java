package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class oz5 extends l6b {
    public final yz5 A0;

    public oz5(yz5 yz5Var, Context context, PointF pointF, float f, float f2, cpa cpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, cpaVar, document, obj);
        this.A0 = yz5Var;
    }

    @Override
    public final void q(j49 j49Var) {
        PhotoViewer photoViewer = ((he8) this.A0).d2;
        bic bicVar = photoViewer.G2;
        if (bicVar == null) {
            return;
        }
        long S = bicVar.S();
        long j = photoViewer.r8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        j49Var.P(S - j2);
    }
}
