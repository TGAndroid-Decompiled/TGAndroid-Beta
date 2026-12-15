package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t34 extends x14 {
    public final o54 g0;

    public t34(o54 o54Var, Context context, yxb yxbVar, boolean z, g24 g24Var, boolean z2) {
        super(context, yxbVar, true, false, true, z, 0, g24Var, cyb.u0(cyb.p6, yxbVar), z2);
        this.g0 = o54Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        o54 o54Var = this.g0;
        ArrayList arrayList = o54Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && lj7.s1(o54Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            dlc.h(dlc.t0);
        }
    }

    @Override
    public final boolean g(c44 c44Var) {
        if (!c44Var.f && !this.g0.q1.contains(Long.valueOf(c44Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            o54 o54Var = this.g0;
            View view = o54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            o54Var.K.invalidate();
        }
    }
}
