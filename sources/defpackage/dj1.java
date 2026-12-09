package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dj1 extends gf9 {
    public final int c;
    public final iwb d;
    public final fj1 e;

    public dj1(fj1 fj1Var, int i, iwb iwbVar) {
        this.e = fj1Var;
        this.c = i;
        this.d = iwbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.ig9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj1.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ig9(new ozb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(ig9 ig9Var) {
        TLRPC.WallPaper wallPaper;
        fj1 fj1Var = this.e;
        ArrayList arrayList = fj1Var.c;
        int b = ig9Var.b();
        View view = ig9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            mg2 mg2Var = (mg2) arrayList.get(b);
            ozb ozbVar = (ozb) view;
            ozbVar.h(mg2Var.d, false);
            if (mg2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = fj1Var.w;
            }
            ozbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
