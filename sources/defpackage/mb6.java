package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class mb6 extends nmb {
    public final wb6 D0;

    public mb6(wb6 wb6Var, Context context, PointF pointF, float f, float f2, d5b d5bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, d5bVar, document, obj);
        this.D0 = wb6Var;
    }

    @Override
    public final void q(vi9 vi9Var) {
        PhotoViewer photoViewer = ((fs8) this.D0).Y1;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar == null) {
            return;
        }
        long S = a1dVar.S();
        long j = photoViewer.w8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        vi9Var.Q(S - j2);
    }
}
