package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c24 extends g04 {
    public final x34 g0;

    public c24(x34 x34Var, Context context, ysb ysbVar, boolean z, p04 p04Var, boolean z2) {
        super(context, ysbVar, true, false, true, z, 0, p04Var, ctb.v0(ctb.v6, ysbVar), z2);
        this.g0 = x34Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        x34 x34Var = this.g0;
        ArrayList arrayList = x34Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && fg7.s1(x34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            bgc.h(bgc.t0);
        }
    }

    @Override
    public final boolean g(l24 l24Var) {
        if (!l24Var.f && !this.g0.q1.contains(Long.valueOf(l24Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c24.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            x34 x34Var = this.g0;
            View view = x34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            x34Var.K.invalidate();
        }
    }
}
