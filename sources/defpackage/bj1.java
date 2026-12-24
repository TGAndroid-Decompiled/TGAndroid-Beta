package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bj1 extends ai9 {
    public final int c;
    public final k0c d;
    public final dj1 e;

    public bj1(dj1 dj1Var, int i, k0c k0cVar) {
        this.e = dj1Var;
        this.c = i;
        this.d = k0cVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.cj9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj1.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new cj9(new v3c(this.c, 3, this.d, context));
    }

    @Override
    public final void y(cj9 cj9Var) {
        TLRPC.WallPaper wallPaper;
        dj1 dj1Var = this.e;
        ArrayList arrayList = dj1Var.c;
        int b = cj9Var.b();
        View view = cj9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ug2 ug2Var = (ug2) arrayList.get(b);
            v3c v3cVar = (v3c) view;
            v3cVar.h(ug2Var.d, false);
            if (ug2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = dj1Var.w;
            }
            v3cVar.setFallbackWallpaper(wallPaper);
        }
    }
}
