package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ej1 extends dg9 {
    public final int c;
    public final ayb d;
    public final gj1 e;

    public ej1(gj1 gj1Var, int i, ayb aybVar) {
        this.e = gj1Var;
        this.c = i;
        this.d = aybVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.fh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej1.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new fh9(new j1c(this.c, 3, this.d, context));
    }

    @Override
    public final void y(fh9 fh9Var) {
        TLRPC.WallPaper wallPaper;
        gj1 gj1Var = this.e;
        ArrayList arrayList = gj1Var.c;
        int b = fh9Var.b();
        View view = fh9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ug2 ug2Var = (ug2) arrayList.get(b);
            j1c j1cVar = (j1c) view;
            j1cVar.h(ug2Var.d, false);
            if (ug2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = gj1Var.w;
            }
            j1cVar.setFallbackWallpaper(wallPaper);
        }
    }
}
