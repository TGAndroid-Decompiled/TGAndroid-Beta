package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class vac extends lc9 {
    public final cbc a;

    public vac(cbc cbcVar) {
        this.a = cbcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lc9 lc9Var = this.a.E;
        if (lc9Var != null) {
            lc9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cbc cbcVar = this.a;
        bbc bbcVar = cbcVar.s;
        sac sacVar = cbcVar.n;
        lc9 lc9Var = cbcVar.E;
        if (lc9Var != null) {
            lc9Var.b(sacVar, i, i2);
        }
        if (i2 > 0 && sacVar.getAdapter() == bbcVar && cbcVar.K && !bbcVar.r && !bbcVar.s) {
            if (cbcVar.r.M0() >= ((bbcVar.x + 1) - ((bbcVar.w + 1) * 10)) - 1) {
                cbc cbcVar2 = bbcVar.y;
                if (cbcVar2.K && !bbcVar.r && !bbcVar.s) {
                    bbcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = bbcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(cbcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new ou9(bbcVar, (byte) 18));
                }
            }
        }
    }
}
