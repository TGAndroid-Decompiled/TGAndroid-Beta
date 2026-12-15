package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ej1 extends cg9 {
    public final int c;
    public final yxb d;
    public final gj1 e;

    public ej1(gj1 gj1Var, int i, yxb yxbVar) {
        this.e = gj1Var;
        this.c = i;
        this.d = yxbVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.eh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej1.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new eh9(new h1c(this.c, 3, this.d, context));
    }

    @Override
    public final void y(eh9 eh9Var) {
        TLRPC.WallPaper wallPaper;
        gj1 gj1Var = this.e;
        ArrayList arrayList = gj1Var.c;
        int b = eh9Var.b();
        View view = eh9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ug2 ug2Var = (ug2) arrayList.get(b);
            h1c h1cVar = (h1c) view;
            h1cVar.h(ug2Var.d, false);
            if (ug2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = gj1Var.w;
            }
            h1cVar.setFallbackWallpaper(wallPaper);
        }
    }
}
