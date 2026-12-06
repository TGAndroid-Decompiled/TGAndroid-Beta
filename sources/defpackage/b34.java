package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b34 extends f14 {
    public final w44 g0;

    public b34(w44 w44Var, Context context, nvb nvbVar, boolean z, o14 o14Var, boolean z2) {
        super(context, nvbVar, true, false, true, z, 0, o14Var, svb.w0(svb.v6, nvbVar), z2);
        this.g0 = w44Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        w44 w44Var = this.g0;
        ArrayList arrayList = w44Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && qh7.s1(w44Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            uic.h(uic.t0);
        }
    }

    @Override
    public final boolean g(k34 k34Var) {
        if (!k34Var.f && !this.g0.q1.contains(Long.valueOf(k34Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            w44 w44Var = this.g0;
            View view = w44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            w44Var.K.invalidate();
        }
    }
}
