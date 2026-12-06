package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class f92 implements f62, i32 {
    public final o92 a;
    public final b32 b;

    public f92(o92 o92Var, b32 b32Var) {
        this.a = o92Var;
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
            o92 o92Var = this.a;
            o92Var.K.U1(pageblockmap);
            o92Var.r0(true);
            b32Var.W(true);
            return;
        }
        b32Var.W(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((k97) arrayList.get(0));
        }
        this.b.W(true);
    }
}
