package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class a92 implements y52, c32 {
    public final h92 a;
    public final v22 b;

    public a92(h92 h92Var, v22 v22Var) {
        this.a = h92Var;
        this.b = v22Var;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        v22 v22Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            h92 h92Var = this.a;
            h92Var.N.W1(pageblockmap);
            h92Var.s0(true);
            v22Var.V(true);
            return;
        }
        v22Var.V(true);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((xa7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
