package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class i26 extends p9b {
    public final s26 A0;

    public i26(s26 s26Var, Context context, PointF pointF, float f, float f2, fsa fsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, fsaVar, document, obj);
        this.A0 = s26Var;
    }

    @Override
    public final void q(k79 k79Var) {
        PhotoViewer photoViewer = ((jh8) this.A0).n2;
        llc llcVar = photoViewer.G2;
        if (llcVar == null) {
            return;
        }
        long S = llcVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        k79Var.Q(S - j2);
    }
}
