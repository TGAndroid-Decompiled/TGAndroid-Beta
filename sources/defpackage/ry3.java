package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ry3 extends x04 {
    public final byte j0 = 0;
    public final FrameLayout k0;

    public ry3(w34 w34Var, Context context, wue wueVar, boolean z, h14 h14Var, boolean z2) {
        super(context, wueVar, true, false, true, z, 0, h14Var, ave.u0(ave.p6, wueVar), z2);
        this.k0 = w34Var;
    }

    @Override
    public final boolean d() {
        switch (this.j0) {
            case 1:
                return ((w34) this.k0).Y0;
            default:
                return super.d();
        }
    }

    @Override
    public final void e() {
        switch (this.j0) {
            case 1:
                w34 w34Var = (w34) this.k0;
                ArrayList arrayList = w34Var.r1;
                if (arrayList.size() > 0 && ((szc) arrayList.get(0)).set != null && gg7.w1(w34Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((szc) arrayList.get(0)).set.id) {
                    zhf.h(zhf.w0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean g(o24 o24Var) {
        switch (this.j0) {
            case 1:
                if (!o24Var.f && !((w34) this.k0).t1.contains(Long.valueOf(o24Var.b.id))) {
                    return false;
                }
                return true;
            default:
                return super.g(o24Var);
        }
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        switch (this.j0) {
            case 1:
                return ((w34) this.k0).h2;
            default:
                return super.getEmojiColorFilter();
        }
    }

    @Override
    public final boolean h(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry3.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.j0) {
            case 1:
                w34 w34Var = (w34) this.k0;
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    View view = w34Var.S;
                    if (view != null) {
                        view.setTranslationY(f);
                    }
                    w34Var.N.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public ry3(uy3 uy3Var, Context context, wue wueVar) {
        super(context, wueVar, false, false, false, true, 0, null, ave.u0(ave.p6, wueVar), false);
        this.k0 = uy3Var;
    }
}
