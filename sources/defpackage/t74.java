package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t74 extends y54 {
    public final n94 j0;

    public t74(n94 n94Var, Context context, z6c z6cVar, boolean z, h64 h64Var, boolean z2) {
        super(context, z6cVar, true, false, true, z, 0, h64Var, d7c.u0(d7c.p6, z6cVar), z2);
        this.j0 = n94Var;
    }

    @Override
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override
    public final void e() {
        n94 n94Var = this.j0;
        ArrayList arrayList = n94Var.r1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && cq7.w1(n94Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            yuc.h(yuc.w0);
        }
    }

    @Override
    public final boolean g(b84 b84Var) {
        if (!b84Var.f && !this.j0.t1.contains(Long.valueOf(b84Var.b.id))) {
            return false;
        }
        return true;
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    @Override
    public final boolean h(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t74.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            n94 n94Var = this.j0;
            View view = n94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            n94Var.N.invalidate();
        }
    }
}
