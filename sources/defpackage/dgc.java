package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class dgc extends ug9 {
    public final kgc a;

    public dgc(kgc kgcVar) {
        this.a = kgcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ug9 ug9Var = this.a.E;
        if (ug9Var != null) {
            ug9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kgc kgcVar = this.a;
        jgc jgcVar = kgcVar.s;
        agc agcVar = kgcVar.n;
        ug9 ug9Var = kgcVar.E;
        if (ug9Var != null) {
            ug9Var.b(agcVar, i, i2);
        }
        if (i2 > 0 && agcVar.getAdapter() == jgcVar && kgcVar.K && !jgcVar.r && !jgcVar.s) {
            if (kgcVar.r.M0() >= ((jgcVar.x + 1) - ((jgcVar.w + 1) * 10)) - 1) {
                kgc kgcVar2 = jgcVar.y;
                if (kgcVar2.K && !jgcVar.r && !jgcVar.s) {
                    jgcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = jgcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(kgcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new uv9(jgcVar, (byte) 19));
                }
            }
        }
    }
}
