package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uh1 extends qa9 {
    public final int c;
    public final trb d;
    public final wh1 e;

    public uh1(wh1 wh1Var, int i, trb trbVar) {
        this.e = wh1Var;
        this.c = i;
        this.d = trbVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.ub9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh1.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ub9(new xub(this.c, 3, this.d, context));
    }

    @Override
    public final void y(ub9 ub9Var) {
        TLRPC.WallPaper wallPaper;
        wh1 wh1Var = this.e;
        ArrayList arrayList = wh1Var.c;
        int b = ub9Var.b();
        View view = ub9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            xe2 xe2Var = (xe2) arrayList.get(b);
            xub xubVar = (xub) view;
            xubVar.h(xe2Var.d, false);
            if (xe2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = wh1Var.w;
            }
            xubVar.setFallbackWallpaper(wallPaper);
        }
    }
}
