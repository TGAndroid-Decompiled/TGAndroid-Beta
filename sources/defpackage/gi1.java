package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gi1 extends tb9 {
    public final int c;
    public final atb d;
    public final ii1 e;

    public gi1(ii1 ii1Var, int i, atb atbVar) {
        this.e = ii1Var;
        this.c = i;
        this.d = atbVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.zc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi1.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new zc9(new ewb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(zc9 zc9Var) {
        TLRPC.WallPaper wallPaper;
        ii1 ii1Var = this.e;
        ArrayList arrayList = ii1Var.c;
        int b = zc9Var.b();
        View view = zc9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            qf2 qf2Var = (qf2) arrayList.get(b);
            ewb ewbVar = (ewb) view;
            ewbVar.h(qf2Var.d, false);
            if (qf2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = ii1Var.w;
            }
            ewbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
