package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ej1 extends zf9 {
    public final int c;
    public final rxb d;
    public final gj1 e;

    public ej1(gj1 gj1Var, int i, rxb rxbVar) {
        this.e = gj1Var;
        this.c = i;
        this.d = rxbVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.bh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej1.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new bh9(new a1c(this.c, 3, this.d, context));
    }

    @Override
    public final void y(bh9 bh9Var) {
        TLRPC.WallPaper wallPaper;
        gj1 gj1Var = this.e;
        ArrayList arrayList = gj1Var.c;
        int b = bh9Var.b();
        View view = bh9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ug2 ug2Var = (ug2) arrayList.get(b);
            a1c a1cVar = (a1c) view;
            a1cVar.h(ug2Var.d, false);
            if (ug2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = gj1Var.w;
            }
            a1cVar.setFallbackWallpaper(wallPaper);
        }
    }
}
