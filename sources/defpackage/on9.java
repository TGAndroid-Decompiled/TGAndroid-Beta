package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class on9 implements f62, i32 {
    public final yn9 a;
    public final b32 b;

    public on9(yn9 yn9Var, b32 b32Var) {
        this.a = yn9Var;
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
            this.a.Q.U1(pageblockmap);
            b32Var.W(true);
            return;
        }
        b32Var.W(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.Q.d2((k97) arrayList.get(0));
        }
        this.b.W(true);
    }
}
