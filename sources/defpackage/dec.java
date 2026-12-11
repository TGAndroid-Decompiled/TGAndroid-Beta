package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class dec extends pf9 {
    public final kec a;

    public dec(kec kecVar) {
        this.a = kecVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        pf9 pf9Var = this.a.E;
        if (pf9Var != null) {
            pf9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kec kecVar = this.a;
        jec jecVar = kecVar.s;
        aec aecVar = kecVar.n;
        pf9 pf9Var = kecVar.E;
        if (pf9Var != null) {
            pf9Var.b(aecVar, i, i2);
        }
        if (i2 > 0 && aecVar.getAdapter() == jecVar && kecVar.K && !jecVar.r && !jecVar.s) {
            if (kecVar.r.M0() >= ((jecVar.x + 1) - ((jecVar.w + 1) * 10)) - 1) {
                kec kecVar2 = jecVar.y;
                if (kecVar2.K && !jecVar.r && !jecVar.s) {
                    jecVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = jecVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(kecVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new lu9(jecVar, (byte) 19));
                }
            }
        }
    }
}
