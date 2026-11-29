package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class md5 extends t99 {
    public be2 c;
    public final int d;
    public ArrayList f;
    public y85 h;
    public final db5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public md5(be2 be2Var, int i, db5 db5Var) {
        this.c = be2Var;
        this.d = i;
        this.n = db5Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void E(kb5 kb5Var, boolean z) {
        if (z) {
            if (kb5Var.getRenderer() == null) {
                kb5Var.setRenderer(ec5.c(this.f, this.h, null, null, kb5Var, kb5Var.getParticipant(), this.c, this.n));
            }
        } else if (kb5Var.getRenderer() != null) {
            kb5Var.getRenderer().setTabletGridView(null);
            kb5Var.setRenderer(null);
        }
    }

    public final int F() {
        u99 u99Var = this.n.f4;
        int size = this.e.size();
        if (size <= 1) {
            return u99Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return u99Var.getMeasuredHeight() / 2;
        }
        return (int) (u99Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, y85 y85Var) {
        this.f = arrayList;
        this.h = y85Var;
    }

    public final void H(u99 u99Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < u99Var.getChildCount(); i++) {
                View childAt = u99Var.getChildAt(i);
                if (childAt instanceof kb5) {
                    kb5 kb5Var = (kb5) childAt;
                    if (kb5Var.getParticipant() != null) {
                        E(kb5Var, z);
                    }
                }
            }
        }
    }

    public final void I(u99 u99Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            l08.a(new l62(this, arrayList2, (byte) 3), true).c(this);
            hm.V3(u99Var);
            return;
        }
        arrayList.clear();
        arrayList.addAll(this.c.f);
        f();
    }

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final void t(defpackage.xa9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md5.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new xa9(new xa5(this, viewGroup.getContext()));
    }
}
