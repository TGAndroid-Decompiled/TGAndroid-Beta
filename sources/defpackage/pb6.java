package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class pb6 extends mnb {
    public final zb6 D0;

    public pb6(zb6 zb6Var, Context context, PointF pointF, float f, float f2, c6b c6bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, c6bVar, document, obj);
        this.D0 = zb6Var;
    }

    @Override
    public final void q(vj9 vj9Var) {
        PhotoViewer photoViewer = ((ft8) this.D0).Y1;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar == null) {
            return;
        }
        long S = m2dVar.S();
        long j = photoViewer.w8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        vj9Var.Q(S - j2);
    }
}
