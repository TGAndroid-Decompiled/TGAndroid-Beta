package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class j56 extends xbb {
    public final t56 D0;

    public j56(t56 t56Var, Context context, PointF pointF, float f, float f2, uua uuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, uuaVar, document, obj);
        this.D0 = t56Var;
    }

    @Override
    public final void q(pa9 pa9Var) {
        PhotoViewer photoViewer = ((rk8) this.D0).Y1;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return;
        }
        long S = ccfVar.S();
        long j = photoViewer.w8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        pa9Var.Q(S - j2);
    }
}
