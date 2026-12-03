package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class k26 extends q9b {
    public final u26 A0;

    public k26(u26 u26Var, Context context, PointF pointF, float f, float f2, gsa gsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, gsaVar, document, obj);
        this.A0 = u26Var;
    }

    @Override
    public final void q(l79 l79Var) {
        PhotoViewer photoViewer = ((kh8) this.A0).n2;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar == null) {
            return;
        }
        long S = mlcVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        l79Var.Q(S - j2);
    }
}
