package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ui1 extends lc9 {
    public final int c;
    public final stb d;
    public final wi1 e;

    public ui1(wi1 wi1Var, int i, stb stbVar) {
        this.e = wi1Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui1.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new pd9(new wwb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(pd9 pd9Var) {
        TLRPC.WallPaper wallPaper;
        wi1 wi1Var = this.e;
        ArrayList arrayList = wi1Var.c;
        int b = pd9Var.b();
        View view = pd9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            eg2 eg2Var = (eg2) arrayList.get(b);
            wwb wwbVar = (wwb) view;
            wwbVar.h(eg2Var.d, false);
            if (eg2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = wi1Var.w;
            }
            wwbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
