package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qk1 extends no9 {
    public final int c;
    public final krd d;
    public final sk1 e;

    public qk1(sk1 sk1Var, int i, krd krdVar) {
        this.e = sk1Var;
        this.c = i;
        this.d = krdVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.pp9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk1.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new pp9(new wud(this.c, 3, this.d, context));
    }

    @Override
    public final void y(pp9 pp9Var) {
        TLRPC.WallPaper wallPaper;
        sk1 sk1Var = this.e;
        ArrayList arrayList = sk1Var.c;
        int b = pp9Var.b();
        View view = pp9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            si2 si2Var = (si2) arrayList.get(b);
            wud wudVar = (wud) view;
            wudVar.h(si2Var.d, false);
            if (si2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = sk1Var.w;
            }
            wudVar.setFallbackWallpaper(wallPaper);
        }
    }
}
