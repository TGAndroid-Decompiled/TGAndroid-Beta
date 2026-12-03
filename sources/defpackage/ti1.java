package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ti1 extends kc9 {
    public final int c;
    public final rtb d;
    public final vi1 e;

    public ti1(vi1 vi1Var, int i, rtb rtbVar) {
        this.e = vi1Var;
        this.c = i;
        this.d = rtbVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.od9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new od9(new wwb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(od9 od9Var) {
        TLRPC.WallPaper wallPaper;
        vi1 vi1Var = this.e;
        ArrayList arrayList = vi1Var.c;
        int b = od9Var.b();
        View view = od9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            dg2 dg2Var = (dg2) arrayList.get(b);
            wwb wwbVar = (wwb) view;
            wwbVar.h(dg2Var.d, false);
            if (dg2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = vi1Var.w;
            }
            wwbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
