package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getOldFeaturedStickers;
public final class tpc extends lo9 {
    public final aqc a;

    public tpc(aqc aqcVar) {
        this.a = aqcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lo9 lo9Var = this.a.H;
        if (lo9Var != null) {
            lo9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        aqc aqcVar = this.a;
        zpc zpcVar = aqcVar.s;
        qpc qpcVar = aqcVar.n;
        lo9 lo9Var = aqcVar.H;
        if (lo9Var != null) {
            lo9Var.b(qpcVar, i, i2);
        }
        if (i2 > 0 && qpcVar.getAdapter() == zpcVar && aqcVar.N && !zpcVar.r && !zpcVar.s) {
            if (aqcVar.r.M0() >= ((zpcVar.x + 1) - ((zpcVar.w + 1) * 10)) - 1) {
                aqc aqcVar2 = zpcVar.y;
                if (aqcVar2.N && !zpcVar.r && !zpcVar.s) {
                    zpcVar.r = true;
                    TLMethod_messages_getOldFeaturedStickers tLMethod_messages_getOldFeaturedStickers = new TLMethod_messages_getOldFeaturedStickers();
                    tLMethod_messages_getOldFeaturedStickers.offset = zpcVar.n.size();
                    tLMethod_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(aqcVar2.a).sendRequest(tLMethod_messages_getOldFeaturedStickers, new aja(zpcVar, (byte) 17));
                }
            }
        }
    }
}
