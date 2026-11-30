package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c14 extends gz3 {
    public final x24 g0;

    public c14(x24 x24Var, Context context, kqb kqbVar, boolean z, pz3 pz3Var, boolean z2) {
        super(context, kqbVar, true, false, true, z, 0, pz3Var, pqb.v0(pqb.v6, kqbVar), z2);
        this.g0 = x24Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        x24 x24Var = this.g0;
        ArrayList arrayList = x24Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && ce7.s1(x24Var.d1).Z3.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            pdc.h(pdc.t0);
        }
    }

    @Override
    public final boolean g(l14 l14Var) {
        if (!l14Var.f && !this.g0.q1.contains(Long.valueOf(l14Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c14.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            x24 x24Var = this.g0;
            View view = x24Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            x24Var.K.invalidate();
        }
    }
}
