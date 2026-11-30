package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class s72 implements w42, z12 {
    public final c82 a;
    public final s12 b;

    public s72(c82 c82Var, s12 s12Var) {
        this.a = c82Var;
        this.b = s12Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        s12 s12Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            c82 c82Var = this.a;
            c82Var.r.Q1(pageblockmap);
            c82Var.Z(true);
            s12Var.a(true);
            return;
        }
        s12Var.a(true);
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.r.Z1((a77) arrayList.get(0));
        }
        this.b.a(true);
    }
}
