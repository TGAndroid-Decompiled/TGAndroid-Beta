package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
public final class a44 extends q24 {
    public final t54 j0;

    public a44(t54 t54Var, Context context, wie wieVar, boolean z, a34 a34Var, boolean z2) {
        super(context, wieVar, true, false, true, z, 0, a34Var, aje.u0(aje.p6, wieVar), z2);
        this.j0 = t54Var;
    }

    @Override
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override
    public final void e() {
        t54 t54Var = this.j0;
        ArrayList arrayList = t54Var.r1;
        if (arrayList.size() > 0 && ((rrc) arrayList.get(0)).set != null && gj7.w1(t54Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((rrc) arrayList.get(0)).set.id) {
            b6f.h(b6f.w0);
        }
    }

    @Override
    public final boolean g(i44 i44Var) {
        if (!i44Var.f && !this.j0.t1.contains(Long.valueOf(i44Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a44.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            t54 t54Var = this.j0;
            View view = t54Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            t54Var.N.invalidate();
        }
    }
}
