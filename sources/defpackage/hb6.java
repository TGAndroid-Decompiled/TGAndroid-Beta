package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class hb6 extends fnb {
    public final rb6 D0;

    public hb6(rb6 rb6Var, Context context, PointF pointF, float f, float f2, v5b v5bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, v5bVar, document, obj);
        this.D0 = rb6Var;
    }

    @Override
    public final void q(qj9 qj9Var) {
        PhotoViewer photoViewer = ((bt8) this.D0).Y1;
        rle rleVar = photoViewer.J2;
        if (rleVar == null) {
            return;
        }
        long S = rleVar.S();
        long j = photoViewer.w8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        qj9Var.Q(S - j2);
    }
}
