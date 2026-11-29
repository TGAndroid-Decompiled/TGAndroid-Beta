package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class si1 extends t99 {
    public final int c;
    public final wqb d;
    public final ui1 e;

    public si1(ui1 ui1Var, int i, wqb wqbVar) {
        this.e = ui1Var;
        this.c = i;
        this.d = wqbVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.xa9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si1.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new xa9(new cub(this.c, 3, this.d, context));
    }

    @Override
    public final void y(xa9 xa9Var) {
        TLRPC.WallPaper wallPaper;
        ui1 ui1Var = this.e;
        ArrayList arrayList = ui1Var.c;
        int b = xa9Var.b();
        View view = xa9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            tf2 tf2Var = (tf2) arrayList.get(b);
            cub cubVar = (cub) view;
            cubVar.h(tf2Var.d, false);
            if (tf2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = ui1Var.w;
            }
            cubVar.setFallbackWallpaper(wallPaper);
        }
    }
}
