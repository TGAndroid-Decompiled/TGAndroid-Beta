package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p74 extends u54 {
    public final j94 j0;

    public p74(j94 j94Var, Context context, krd krdVar, boolean z, d64 d64Var, boolean z2) {
        super(context, krdVar, true, false, true, z, 0, d64Var, ord.u0(ord.p6, krdVar), z2);
        this.j0 = j94Var;
    }

    @Override
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override
    public final void e() {
        j94 j94Var = this.j0;
        ArrayList arrayList = j94Var.r1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && kq7.w1(j94Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            mfe.h(mfe.w0);
        }
    }

    @Override
    public final boolean g(x74 x74Var) {
        if (!x74Var.f && !this.j0.t1.contains(Long.valueOf(x74Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p74.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            j94 j94Var = this.j0;
            View view = j94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            j94Var.N.invalidate();
        }
    }
}
