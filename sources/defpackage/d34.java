package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d34 extends i14 {
    public final y44 g0;

    public d34(y44 y44Var, Context context, ewb ewbVar, boolean z, r14 r14Var, boolean z2) {
        super(context, ewbVar, true, false, true, z, 0, r14Var, jwb.w0(jwb.v6, ewbVar), z2);
        this.g0 = y44Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        y44 y44Var = this.g0;
        ArrayList arrayList = y44Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && li7.s1(y44Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            djc.h(djc.t0);
        }
    }

    @Override
    public final boolean g(m34 m34Var) {
        if (!m34Var.f && !this.g0.q1.contains(Long.valueOf(m34Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d34.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            y44 y44Var = this.g0;
            View view = y44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            y44Var.K.invalidate();
        }
    }
}
