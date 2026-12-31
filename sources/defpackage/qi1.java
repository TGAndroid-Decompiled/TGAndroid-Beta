package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qi1 extends qb9 {
    public final int c;
    public final wue d;
    public final ri1 e;

    public qi1(ri1 ri1Var, int i, wue wueVar) {
        this.e = ri1Var;
        this.c = i;
        this.d = wueVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.rc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi1.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new rc9(new vxe(this.c, 3, this.d, context));
    }

    @Override
    public final void y(rc9 rc9Var) {
        ibd ibdVar;
        ri1 ri1Var = this.e;
        ArrayList arrayList = ri1Var.c;
        int b = rc9Var.b();
        View view = rc9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ve2 ve2Var = (ve2) arrayList.get(b);
            vxe vxeVar = (vxe) view;
            vxeVar.h(ve2Var.d, false);
            if (ve2Var.a.b) {
                ibdVar = null;
            } else {
                ibdVar = ri1Var.w;
            }
            vxeVar.setFallbackWallpaper(ibdVar);
        }
    }
}
