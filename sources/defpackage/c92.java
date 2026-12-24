package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class c92 implements a62, b32 {
    public final l92 a;
    public final u22 b;

    public c92(l92 l92Var, u22 u22Var) {
        this.a = l92Var;
        this.b = u22Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        u22 u22Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            l92 l92Var = this.a;
            l92Var.K.V1(pageblockmap);
            l92Var.s0(true);
            u22Var.V(true);
            return;
        }
        u22Var.V(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.e2((fc7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
