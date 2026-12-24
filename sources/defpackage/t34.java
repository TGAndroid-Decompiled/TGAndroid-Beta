package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t34 extends x14 {
    public final n54 g0;

    public t34(n54 n54Var, Context context, k0c k0cVar, boolean z, g24 g24Var, boolean z2) {
        super(context, k0cVar, true, false, true, z, 0, g24Var, p0c.u0(p0c.p6, k0cVar), z2);
        this.g0 = n54Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        n54 n54Var = this.g0;
        ArrayList arrayList = n54Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && pk7.u1(n54Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            znc.h(znc.t0);
        }
    }

    @Override
    public final boolean g(b44 b44Var) {
        if (!b44Var.f && !this.g0.q1.contains(Long.valueOf(b44Var.b.id))) {
            return false;
        }
        return true;
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.e2;
    }

    @Override
    public final boolean h(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            n54 n54Var = this.g0;
            View view = n54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            n54Var.K.invalidate();
        }
    }
}
