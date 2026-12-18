package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ga6 extends olb {
    public final ra6 D0;

    public ga6(ra6 ra6Var, Context context, PointF pointF, float f, float f2, g4b g4bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, g4bVar, document, obj);
        this.D0 = ra6Var;
    }

    @Override
    public final void q(bi9 bi9Var) {
        PhotoViewer photoViewer = ((sr8) this.D0).X1;
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null) {
            return;
        }
        long S = b0dVar.S();
        long j = photoViewer.w8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        bi9Var.Q(S - j2);
    }
}
