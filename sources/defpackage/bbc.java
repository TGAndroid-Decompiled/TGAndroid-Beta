package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class bbc extends pc9 {
    public final ibc a;

    public bbc(ibc ibcVar) {
        this.a = ibcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        pc9 pc9Var = this.a.E;
        if (pc9Var != null) {
            pc9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ibc ibcVar = this.a;
        hbc hbcVar = ibcVar.s;
        yac yacVar = ibcVar.n;
        pc9 pc9Var = ibcVar.E;
        if (pc9Var != null) {
            pc9Var.b(yacVar, i, i2);
        }
        if (i2 > 0 && yacVar.getAdapter() == hbcVar && ibcVar.K && !hbcVar.r && !hbcVar.s) {
            if (ibcVar.r.M0() >= ((hbcVar.x + 1) - ((hbcVar.w + 1) * 10)) - 1) {
                ibc ibcVar2 = hbcVar.y;
                if (ibcVar2.K && !hbcVar.r && !hbcVar.s) {
                    hbcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = hbcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(ibcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new su9(hbcVar, (byte) 18));
                }
            }
        }
    }
}
