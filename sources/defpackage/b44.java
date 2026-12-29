package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
public final class b44 extends r24 {
    public final u54 j0;

    public b44(u54 u54Var, Context context, ule uleVar, boolean z, b34 b34Var, boolean z2) {
        super(context, uleVar, true, false, true, z, 0, b34Var, yle.u0(yle.p6, uleVar), z2);
        this.j0 = u54Var;
    }

    @Override
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override
    public final void e() {
        u54 u54Var = this.j0;
        ArrayList arrayList = u54Var.r1;
        if (arrayList.size() > 0 && ((juc) arrayList.get(0)).set != null && mk7.w1(u54Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((juc) arrayList.get(0)).set.id) {
            t9f.h(t9f.w0);
        }
    }

    @Override
    public final boolean g(j44 j44Var) {
        if (!j44Var.f && !this.j0.t1.contains(Long.valueOf(j44Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b44.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            u54 u54Var = this.j0;
            View view = u54Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            u54Var.N.invalidate();
        }
    }
}
