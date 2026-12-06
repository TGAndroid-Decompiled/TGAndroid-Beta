package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class odc extends ue9 {
    public final vdc a;

    public odc(vdc vdcVar) {
        this.a = vdcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var = this.a.E;
        if (ue9Var != null) {
            ue9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vdc vdcVar = this.a;
        udc udcVar = vdcVar.s;
        ldc ldcVar = vdcVar.n;
        ue9 ue9Var = vdcVar.E;
        if (ue9Var != null) {
            ue9Var.b(ldcVar, i, i2);
        }
        if (i2 > 0 && ldcVar.getAdapter() == udcVar && vdcVar.K && !udcVar.r && !udcVar.s) {
            if (vdcVar.r.M0() >= ((udcVar.x + 1) - ((udcVar.w + 1) * 10)) - 1) {
                vdc vdcVar2 = udcVar.y;
                if (vdcVar2.K && !udcVar.r && !udcVar.s) {
                    udcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = udcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(vdcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new yt9(udcVar, (byte) 19));
                }
            }
        }
    }
}
