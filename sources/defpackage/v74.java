package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v74 extends a64 {
    public final p94 j0;

    public v74(p94 p94Var, Context context, h8c h8cVar, boolean z, j64 j64Var, boolean z2) {
        super(context, h8cVar, true, false, true, z, 0, j64Var, l8c.u0(l8c.p6, h8cVar), z2);
        this.j0 = p94Var;
    }

    @Override
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override
    public final void e() {
        p94 p94Var = this.j0;
        ArrayList arrayList = p94Var.r1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && pq7.v1(p94Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            hwc.h(hwc.w0);
        }
    }

    @Override
    public final boolean g(d84 d84Var) {
        if (!d84Var.f && !this.j0.t1.contains(Long.valueOf(d84Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v74.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            p94 p94Var = this.j0;
            View view = p94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            p94Var.N.invalidate();
        }
    }
}
