package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class hq9 implements z52, d32 {
    public final qq9 a;
    public final w22 b;

    public hq9(qq9 qq9Var, w22 w22Var) {
        this.a = qq9Var;
        this.b = w22Var;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        w22 w22Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            this.a.T.W1(pageblockmap);
            w22Var.W(true);
            return;
        }
        w22Var.W(true);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.T.f2((dc7) arrayList.get(0));
        }
        this.b.W(true);
    }
}
