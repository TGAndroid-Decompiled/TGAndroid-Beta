package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fj1 extends jf9 {
    public final int c;
    public final wie d;
    public final hj1 e;

    public fj1(hj1 hj1Var, int i, wie wieVar) {
        this.e = hj1Var;
        this.c = i;
        this.d = wieVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.kg9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj1.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new kg9(new bme(this.c, 3, this.d, context));
    }

    @Override
    public final void y(kg9 kg9Var) {
        s1d s1dVar;
        hj1 hj1Var = this.e;
        ArrayList arrayList = hj1Var.c;
        int b = kg9Var.b();
        View view = kg9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            gg2 gg2Var = (gg2) arrayList.get(b);
            bme bmeVar = (bme) view;
            bmeVar.h(gg2Var.d, false);
            if (gg2Var.a.b) {
                s1dVar = null;
            } else {
                s1dVar = hj1Var.w;
            }
            bmeVar.setFallbackWallpaper(s1dVar);
        }
    }
}
