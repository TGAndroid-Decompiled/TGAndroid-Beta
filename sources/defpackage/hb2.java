package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class hb2 implements f82, h52 {
    public final qb2 a;
    public final a52 b;

    public hb2(qb2 qb2Var, a52 a52Var) {
        this.a = qb2Var;
        this.b = a52Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        a52 a52Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            qb2 qb2Var = this.a;
            qb2Var.N.V1(pageblockmap);
            qb2Var.r0(true);
            a52Var.V(true);
            return;
        }
        a52Var.V(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.e2((fi7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
