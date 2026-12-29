package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class gj1 extends bh9 {
    public final int c;
    public final ule d;
    public final ij1 e;

    public gj1(ij1 ij1Var, int i, ule uleVar) {
        this.e = ij1Var;
        this.c = i;
        this.d = uleVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.ci9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj1.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ci9(new zoe(this.c, 3, this.d, context));
    }

    @Override
    public final void y(ci9 ci9Var) {
        m4d m4dVar;
        ij1 ij1Var = this.e;
        ArrayList arrayList = ij1Var.c;
        int b = ci9Var.b();
        View view = ci9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            hg2 hg2Var = (hg2) arrayList.get(b);
            zoe zoeVar = (zoe) view;
            zoeVar.h(hg2Var.d, false);
            if (hg2Var.a.b) {
                m4dVar = null;
            } else {
                m4dVar = ij1Var.w;
            }
            zoeVar.setFallbackWallpaper(m4dVar);
        }
    }
}
