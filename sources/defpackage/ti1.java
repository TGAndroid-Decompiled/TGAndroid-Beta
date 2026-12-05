package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ti1 extends sd9 {
    public final int c;
    public final hvb d;
    public final vi1 e;

    public ti1(vi1 vi1Var, int i, hvb hvbVar) {
        this.e = vi1Var;
        this.c = i;
        this.d = hvbVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.ue9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ue9(new nyb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(ue9 ue9Var) {
        TLRPC.WallPaper wallPaper;
        vi1 vi1Var = this.e;
        ArrayList arrayList = vi1Var.c;
        int b = ue9Var.b();
        View view = ue9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            dg2 dg2Var = (dg2) arrayList.get(b);
            nyb nybVar = (nyb) view;
            nybVar.h(dg2Var.d, false);
            if (dg2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = vi1Var.w;
            }
            nybVar.setFallbackWallpaper(wallPaper);
        }
    }
}
