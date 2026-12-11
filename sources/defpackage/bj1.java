package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bj1 extends xe9 {
    public final int c;
    public final ewb d;
    public final dj1 e;

    public bj1(dj1 dj1Var, int i, ewb ewbVar) {
        this.e = dj1Var;
        this.c = i;
        this.d = ewbVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.zf9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj1.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new zf9(new jzb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(zf9 zf9Var) {
        TLRPC.WallPaper wallPaper;
        dj1 dj1Var = this.e;
        ArrayList arrayList = dj1Var.c;
        int b = zf9Var.b();
        View view = zf9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            lg2 lg2Var = (lg2) arrayList.get(b);
            jzb jzbVar = (jzb) view;
            jzbVar.h(lg2Var.d, false);
            if (lg2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = dj1Var.w;
            }
            jzbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
