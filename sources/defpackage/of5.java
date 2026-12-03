package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class of5 extends lc9 {
    public me2 c;
    public final int d;
    public ArrayList f;
    public ab5 h;
    public final fd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public of5(me2 me2Var, int i, fd5 fd5Var) {
        this.c = me2Var;
        this.d = i;
        this.n = fd5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(md5 md5Var, boolean z) {
        if (z) {
            if (md5Var.getRenderer() == null) {
                md5Var.setRenderer(ge5.c(this.f, this.h, null, null, md5Var, md5Var.getParticipant(), this.c, this.n));
            }
        } else if (md5Var.getRenderer() != null) {
            md5Var.getRenderer().setTabletGridView(null);
            md5Var.setRenderer(null);
        }
    }

    public final int F() {
        mc9 mc9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return mc9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return mc9Var.getMeasuredHeight() / 2;
        }
        return (int) (mc9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ab5 ab5Var) {
        this.f = arrayList;
        this.h = ab5Var;
    }

    public final void H(mc9 mc9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof md5) {
                    md5 md5Var = (md5) childAt;
                    if (md5Var.getParticipant() != null) {
                        E(md5Var, z);
                    }
                }
            }
        }
    }

    public final void I(mc9 mc9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            b38.a(new v62(this, arrayList2, (byte) 3), true).c(this);
            pl.X3(mc9Var);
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
    public final void t(defpackage.pd9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new zc5(this, viewGroup.getContext()));
    }
}
