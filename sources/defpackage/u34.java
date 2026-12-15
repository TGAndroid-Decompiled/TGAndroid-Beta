package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u34 extends y14 {
    public final p54 g0;

    public u34(p54 p54Var, Context context, ayb aybVar, boolean z, h24 h24Var, boolean z2) {
        super(context, aybVar, true, false, true, z, 0, h24Var, eyb.u0(eyb.p6, aybVar), z2);
        this.g0 = p54Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        p54 p54Var = this.g0;
        ArrayList arrayList = p54Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && mj7.s1(p54Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            glc.h(glc.t0);
        }
    }

    @Override
    public final boolean g(d44 d44Var) {
        if (!d44Var.f && !this.g0.q1.contains(Long.valueOf(d44Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            p54 p54Var = this.g0;
            View view = p54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            p54Var.K.invalidate();
        }
    }
}
