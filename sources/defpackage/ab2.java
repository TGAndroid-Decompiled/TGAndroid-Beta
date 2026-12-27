package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ab2 implements y72, a52 {
    public final ib2 a;
    public final t42 b;

    public ab2(ib2 ib2Var, t42 t42Var) {
        this.a = ib2Var;
        this.b = t42Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        t42 t42Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            ib2 ib2Var = this.a;
            ib2Var.N.W1(pageblockmap);
            ib2Var.s0(true);
            t42Var.V(true);
            return;
        }
        t42Var.V(true);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((vh7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
