package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f14 extends jz3 {
    public final a34 g0;

    public f14(a34 a34Var, Context context, trb trbVar, boolean z, sz3 sz3Var, boolean z2) {
        super(context, trbVar, true, false, true, z, 0, sz3Var, xrb.v0(xrb.v6, trbVar), z2);
        this.g0 = a34Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        a34 a34Var = this.g0;
        ArrayList arrayList = a34Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && ef7.s1(a34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            wec.h(wec.t0);
        }
    }

    @Override
    public final boolean g(o14 o14Var) {
        if (!o14Var.f && !this.g0.q1.contains(Long.valueOf(o14Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f14.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            a34 a34Var = this.g0;
            View view = a34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            a34Var.K.invalidate();
        }
    }
}
