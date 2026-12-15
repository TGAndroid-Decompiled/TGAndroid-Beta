package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r34 extends v14 {
    public final m54 g0;

    public r34(m54 m54Var, Context context, rxb rxbVar, boolean z, e24 e24Var, boolean z2) {
        super(context, rxbVar, true, false, true, z, 0, e24Var, vxb.u0(vxb.p6, rxbVar), z2);
        this.g0 = m54Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        m54 m54Var = this.g0;
        ArrayList arrayList = m54Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && ij7.s1(m54Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            wkc.h(wkc.t0);
        }
    }

    @Override
    public final boolean g(a44 a44Var) {
        if (!a44Var.f && !this.g0.q1.contains(Long.valueOf(a44Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            m54 m54Var = this.g0;
            View view = m54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            m54Var.K.invalidate();
        }
    }
}
