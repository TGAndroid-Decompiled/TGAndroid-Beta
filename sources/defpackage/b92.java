package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class b92 implements b62, e32 {
    public final k92 a;
    public final x22 b;

    public b92(k92 k92Var, x22 x22Var) {
        this.a = k92Var;
        this.b = x22Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        x22 x22Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            k92 k92Var = this.a;
            k92Var.K.U1(pageblockmap);
            k92Var.r0(true);
            x22Var.W(true);
            return;
        }
        x22Var.W(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((u87) arrayList.get(0));
        }
        this.b.W(true);
    }
}
