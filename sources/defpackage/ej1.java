package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ej1 extends fg9 {
    public final int c;
    public final cyb d;
    public final gj1 e;

    public ej1(gj1 gj1Var, int i, cyb cybVar) {
        this.e = gj1Var;
        this.c = i;
        this.d = cybVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.hh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej1.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new hh9(new l1c(this.c, 3, this.d, context));
    }

    @Override
    public final void y(hh9 hh9Var) {
        TLRPC.WallPaper wallPaper;
        gj1 gj1Var = this.e;
        ArrayList arrayList = gj1Var.c;
        int b = hh9Var.b();
        View view = hh9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ug2 ug2Var = (ug2) arrayList.get(b);
            l1c l1cVar = (l1c) view;
            l1cVar.h(ug2Var.d, false);
            if (ug2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = gj1Var.w;
            }
            l1cVar.setFallbackWallpaper(wallPaper);
        }
    }
}
