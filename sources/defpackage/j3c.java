package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class j3c extends t99 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final o3c e;

    public j3c(o3c o3cVar) {
        this.e = o3cVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        u99 u99Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = u99Var.canScrollVertically(-1);
        l08.a(new l62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            u99Var.x0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.xa9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3c.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        n3c n3cVar = new n3c(this.e, viewGroup.getContext());
        n3cVar.setLayoutParams(new ja9(-1, -2));
        return new xa9(n3cVar);
    }
}
