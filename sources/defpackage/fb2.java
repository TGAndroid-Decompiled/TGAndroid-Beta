package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class fb2 implements d82, f52 {
    public final ob2 a;
    public final y42 b;

    public fb2(ob2 ob2Var, y42 y42Var) {
        this.a = ob2Var;
        this.b = y42Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        y42 y42Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            ob2 ob2Var = this.a;
            ob2Var.N.W1(pageblockmap);
            ob2Var.r0(true);
            y42Var.V(true);
            return;
        }
        y42Var.V(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((qh7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
