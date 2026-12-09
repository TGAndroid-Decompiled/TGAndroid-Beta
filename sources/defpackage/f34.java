package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f34 extends k14 {
    public final a54 g0;

    public f34(a54 a54Var, Context context, iwb iwbVar, boolean z, t14 t14Var, boolean z2) {
        super(context, iwbVar, true, false, true, z, 0, t14Var, nwb.w0(nwb.v6, iwbVar), z2);
        this.g0 = a54Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        a54 a54Var = this.g0;
        ArrayList arrayList = a54Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && xi7.s1(a54Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            njc.h(njc.t0);
        }
    }

    @Override
    public final boolean g(o34 o34Var) {
        if (!o34Var.f && !this.g0.q1.contains(Long.valueOf(o34Var.b.id))) {
            return false;
        }
        return true;
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    @Override
    public final boolean h(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            a54 a54Var = this.g0;
            View view = a54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            a54Var.K.invalidate();
        }
    }
}
