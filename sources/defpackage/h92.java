package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class h92 implements g62, i32 {
    public final q92 a;
    public final b32 b;

    public h92(q92 q92Var, b32 b32Var) {
        this.a = q92Var;
        this.b = b32Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        b32 b32Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            q92 q92Var = this.a;
            q92Var.K.U1(pageblockmap);
            q92Var.s0(true);
            b32Var.W(true);
            return;
        }
        b32Var.W(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((bb7) arrayList.get(0));
        }
        this.b.W(true);
    }
}
