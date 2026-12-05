package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class t26 extends dbb {
    public final d36 A0;

    public t26(d36 d36Var, Context context, PointF pointF, float f, float f2, sta staVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, staVar, document, obj);
        this.A0 = d36Var;
    }

    @Override
    public final void q(u89 u89Var) {
        PhotoViewer photoViewer = ((ri8) this.A0).n2;
        bnc bncVar = photoViewer.G2;
        if (bncVar == null) {
            return;
        }
        long S = bncVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        u89Var.Q(S - j2);
    }
}
