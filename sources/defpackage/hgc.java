package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class hgc extends xg9 {
    public final ogc a;

    public hgc(ogc ogcVar) {
        this.a = ogcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        xg9 xg9Var = this.a.E;
        if (xg9Var != null) {
            xg9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ogc ogcVar = this.a;
        ngc ngcVar = ogcVar.s;
        egc egcVar = ogcVar.n;
        xg9 xg9Var = ogcVar.E;
        if (xg9Var != null) {
            xg9Var.b(egcVar, i, i2);
        }
        if (i2 > 0 && egcVar.getAdapter() == ngcVar && ogcVar.K && !ngcVar.r && !ngcVar.s) {
            if (ogcVar.r.M0() >= ((ngcVar.x + 1) - ((ngcVar.w + 1) * 10)) - 1) {
                ogc ogcVar2 = ngcVar.y;
                if (ogcVar2.K && !ngcVar.r && !ngcVar.s) {
                    ngcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = ngcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(ogcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new xv9(ngcVar, (byte) 19));
                }
            }
        }
    }
}
