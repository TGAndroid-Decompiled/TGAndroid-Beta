package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class a56 extends udb {
    public final k56 A0;

    public a56(k56 k56Var, Context context, PointF pointF, float f, float f2, iwa iwaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, iwaVar, document, obj);
        this.A0 = k56Var;
    }

    @Override
    public final void q(eb9 eb9Var) {
        PhotoViewer photoViewer = ((zk8) this.A0).U1;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar == null) {
            return;
        }
        long S = vpcVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        eb9Var.Q(S - j2);
    }
}
