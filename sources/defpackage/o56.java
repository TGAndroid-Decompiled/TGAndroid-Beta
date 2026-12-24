package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class o56 extends rfb {
    public final y56 A0;

    public o56(y56 y56Var, Context context, PointF pointF, float f, float f2, jya jyaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, jyaVar, document, obj);
        this.A0 = y56Var;
    }

    @Override
    public final void q(cd9 cd9Var) {
        PhotoViewer photoViewer = ((sm8) this.A0).V1;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar == null) {
            return;
        }
        long S = ctcVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        cd9Var.Q(S - j2);
    }
}
