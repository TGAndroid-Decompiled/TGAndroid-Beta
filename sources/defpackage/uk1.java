package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uk1 extends tn9 {
    public final int c;
    public final z6c d;
    public final wk1 e;

    public uk1(wk1 wk1Var, int i, z6c z6cVar) {
        this.e = wk1Var;
        this.c = i;
        this.d = z6cVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.vo9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk1.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new vo9(new jac(this.c, 3, this.d, context));
    }

    @Override
    public final void y(vo9 vo9Var) {
        TLRPC.WallPaper wallPaper;
        wk1 wk1Var = this.e;
        ArrayList arrayList = wk1Var.c;
        int b = vo9Var.b();
        View view = vo9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            zi2 zi2Var = (zi2) arrayList.get(b);
            jac jacVar = (jac) view;
            jacVar.h(zi2Var.d, false);
            if (zi2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = wk1Var.w;
            }
            jacVar.setFallbackWallpaper(wallPaper);
        }
    }
}
