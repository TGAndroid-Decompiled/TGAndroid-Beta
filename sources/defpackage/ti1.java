package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ti1 extends lc9 {
    public final int c;
    public final stb d;
    public final vi1 e;

    public ti1(vi1 vi1Var, int i, stb stbVar) {
        this.e = vi1Var;
        this.c = i;
        this.d = stbVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.pd9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new pd9(new xwb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(pd9 pd9Var) {
        TLRPC.WallPaper wallPaper;
        vi1 vi1Var = this.e;
        ArrayList arrayList = vi1Var.c;
        int b = pd9Var.b();
        View view = pd9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            dg2 dg2Var = (dg2) arrayList.get(b);
            xwb xwbVar = (xwb) view;
            xwbVar.h(dg2Var.d, false);
            if (dg2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = vi1Var.w;
            }
            xwbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
