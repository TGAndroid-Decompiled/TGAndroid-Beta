package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class jdc extends ke9 {
    public final qdc a;

    public jdc(qdc qdcVar) {
        this.a = qdcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ke9 ke9Var = this.a.E;
        if (ke9Var != null) {
            ke9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qdc qdcVar = this.a;
        pdc pdcVar = qdcVar.s;
        gdc gdcVar = qdcVar.n;
        ke9 ke9Var = qdcVar.E;
        if (ke9Var != null) {
            ke9Var.b(gdcVar, i, i2);
        }
        if (i2 > 0 && gdcVar.getAdapter() == pdcVar && qdcVar.K && !pdcVar.r && !pdcVar.s) {
            if (qdcVar.r.M0() >= ((pdcVar.x + 1) - ((pdcVar.w + 1) * 10)) - 1) {
                qdc qdcVar2 = pdcVar.y;
                if (qdcVar2.K && !pdcVar.r && !pdcVar.s) {
                    pdcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = pdcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(qdcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new lt9(pdcVar, (byte) 20));
                }
            }
        }
    }
}
