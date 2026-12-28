package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ive extends jf9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final nve e;

    public ive(nve nveVar) {
        this.e = nveVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        kf9 kf9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = kf9Var.canScrollVertically(-1);
        s2f.b(new s62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            kf9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.kg9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ive.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        mve mveVar = new mve(this.e, viewGroup.getContext());
        mveVar.setLayoutParams(new wf9(-1, -2));
        return new kg9(mveVar);
    }
}
