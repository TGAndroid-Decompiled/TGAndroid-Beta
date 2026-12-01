package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gi1 extends sb9 {
    public final int c;
    public final ysb d;
    public final ii1 e;

    public gi1(ii1 ii1Var, int i, ysb ysbVar) {
        this.e = ii1Var;
        this.c = i;
        this.d = ysbVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.yc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi1.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new yc9(new cwb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(yc9 yc9Var) {
        TLRPC.WallPaper wallPaper;
        ii1 ii1Var = this.e;
        ArrayList arrayList = ii1Var.c;
        int b = yc9Var.b();
        View view = yc9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            qf2 qf2Var = (qf2) arrayList.get(b);
            cwb cwbVar = (cwb) view;
            cwbVar.h(qf2Var.d, false);
            if (qf2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = ii1Var.w;
            }
            cwbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
