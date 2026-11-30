package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class t9c extends kb9 {
    public final aac a;

    public t9c(aac aacVar) {
        this.a = aacVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        kb9 kb9Var = this.a.E;
        if (kb9Var != null) {
            kb9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        aac aacVar = this.a;
        z9c z9cVar = aacVar.s;
        q9c q9cVar = aacVar.n;
        kb9 kb9Var = aacVar.E;
        if (kb9Var != null) {
            kb9Var.b(q9cVar, i, i2);
        }
        if (i2 > 0 && q9cVar.getAdapter() == z9cVar && aacVar.K && !z9cVar.r && !z9cVar.s) {
            if (aacVar.r.M0() >= ((z9cVar.x + 1) - ((z9cVar.w + 1) * 10)) - 1) {
                aac aacVar2 = z9cVar.y;
                if (aacVar2.K && !z9cVar.r && !z9cVar.s) {
                    z9cVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = z9cVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(aacVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new pt9(z9cVar, (byte) 18));
                }
            }
        }
    }
}
