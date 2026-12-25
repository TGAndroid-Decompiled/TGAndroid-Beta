package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ujc extends tn9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final zjc e;

    public ujc(zjc zjcVar) {
        this.e = zjcVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        un9 un9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = un9Var.canScrollVertically(-1);
        wd8.a(new x82(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            un9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.vo9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujc.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        yjc yjcVar = new yjc(this.e, viewGroup.getContext());
        yjcVar.setLayoutParams(new ho9(-1, -2));
        return new vo9(yjcVar);
    }
}
