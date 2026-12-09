package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class d46 extends hcb {
    public final o46 A0;

    public d46(o46 o46Var, Context context, PointF pointF, float f, float f2, cva cvaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, cvaVar, document, obj);
        this.A0 = o46Var;
    }

    @Override
    public final void q(ia9 ia9Var) {
        PhotoViewer photoViewer = ((ek8) this.A0).T1;
        doc docVar = photoViewer.G2;
        if (docVar == null) {
            return;
        }
        long S = docVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        ia9Var.Q(S - j2);
    }
}
