package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uh1 extends k99 {
    public final int c;
    public final kqb d;
    public final wh1 e;

    public uh1(wh1 wh1Var, int i, kqb kqbVar) {
        this.e = wh1Var;
        this.c = i;
        this.d = kqbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.na9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh1.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new na9(new ptb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(na9 na9Var) {
        TLRPC.WallPaper wallPaper;
        wh1 wh1Var = this.e;
        ArrayList arrayList = wh1Var.c;
        int b = na9Var.b();
        View view = na9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            we2 we2Var = (we2) arrayList.get(b);
            ptb ptbVar = (ptb) view;
            ptbVar.h(we2Var.d, false);
            if (we2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = wh1Var.w;
            }
            ptbVar.setFallbackWallpaper(wallPaper);
        }
    }
}
