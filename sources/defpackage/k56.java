package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class k56 extends qdb {
    public final u56 D0;

    public k56(u56 u56Var, Context context, PointF pointF, float f, float f2, owa owaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, owaVar, document, obj);
        this.D0 = u56Var;
    }

    @Override
    public final void q(ic9 ic9Var) {
        PhotoViewer photoViewer = ((jm8) this.D0).Y1;
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return;
        }
        long S = yffVar.S();
        long j = photoViewer.A8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        ic9Var.Q(S - j2);
    }
}
