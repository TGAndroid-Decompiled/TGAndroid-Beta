package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o64 extends t44 {
    public final i84 j0;

    public o64(i84 i84Var, Context context, f6c f6cVar, boolean z, c54 c54Var, boolean z2) {
        super(context, f6cVar, true, false, true, z, 0, c54Var, j6c.u0(j6c.p6, f6cVar), z2);
        this.j0 = i84Var;
    }

    @Override
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override
    public final void e() {
        i84 i84Var = this.j0;
        ArrayList arrayList = i84Var.r1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && ep7.s1(i84Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            ztc.h(ztc.w0);
        }
    }

    @Override
    public final boolean g(w64 w64Var) {
        if (!w64Var.f && !this.j0.t1.contains(Long.valueOf(w64Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o64.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            i84 i84Var = this.j0;
            View view = i84Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            i84Var.N.invalidate();
        }
    }
}
