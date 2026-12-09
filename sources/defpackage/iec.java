package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class iec extends yf9 {
    public final pec a;

    public iec(pec pecVar) {
        this.a = pecVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yf9 yf9Var = this.a.E;
        if (yf9Var != null) {
            yf9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pec pecVar = this.a;
        oec oecVar = pecVar.s;
        fec fecVar = pecVar.n;
        yf9 yf9Var = pecVar.E;
        if (yf9Var != null) {
            yf9Var.b(fecVar, i, i2);
        }
        if (i2 > 0 && fecVar.getAdapter() == oecVar && pecVar.K && !oecVar.r && !oecVar.s) {
            if (pecVar.r.M0() >= ((oecVar.x + 1) - ((oecVar.w + 1) * 10)) - 1) {
                pec pecVar2 = oecVar.y;
                if (pecVar2.K && !oecVar.r && !oecVar.s) {
                    oecVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = oecVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(pecVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new uu9(oecVar, (byte) 19));
                }
            }
        }
    }
}
