package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gi1 extends pb9 {
    public final int c;
    public final vsb d;
    public final ii1 e;

    public gi1(ii1 ii1Var, int i, vsb vsbVar) {
        this.e = ii1Var;
        this.c = i;
        this.d = vsbVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.vc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi1.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new vc9(new zvb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(vc9 vc9Var) {
        TLRPC.WallPaper wallPaper;
        ii1 ii1Var = this.e;
        ArrayList arrayList = ii1Var.c;
        int b = vc9Var.b();
        View view = vc9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            qf2 qf2Var = (qf2) arrayList.get(b);
            zvb zvbVar = (zvb) view;
            zvbVar.h(qf2Var.d, false);
            if (qf2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = ii1Var.w;
            }
            zvbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
