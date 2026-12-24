package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fo5 extends to9 {
    public fh2 c;
    public final int d;
    public ArrayList f;
    public tj5 h;
    public final yl5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fo5(fh2 fh2Var, int i, yl5 yl5Var) {
        this.c = fh2Var;
        this.d = i;
        this.n = yl5Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void E(fm5 fm5Var, boolean z) {
        if (z) {
            if (fm5Var.getRenderer() == null) {
                fm5Var.setRenderer(ym5.c(this.f, this.h, null, null, fm5Var, fm5Var.getParticipant(), this.c, this.n));
            }
        } else if (fm5Var.getRenderer() != null) {
            fm5Var.getRenderer().setTabletGridView(null);
            fm5Var.setRenderer(null);
        }
    }

    public final int F() {
        uo9 uo9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return uo9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return uo9Var.getMeasuredHeight() / 2;
        }
        return (int) (uo9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, tj5 tj5Var) {
        this.f = arrayList;
        this.h = tj5Var;
    }

    public final void H(uo9 uo9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < uo9Var.getChildCount(); i++) {
                View childAt = uo9Var.getChildAt(i);
                if (childAt instanceof fm5) {
                    fm5 fm5Var = (fm5) childAt;
                    if (fm5Var.getParticipant() != null) {
                        E(fm5Var, z);
                    }
                }
            }
        }
    }

    public final void I(uo9 uo9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            v28.a(new z82(this, arrayList2, (byte) 4), true).c(this);
            cn.Z3(uo9Var);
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
    public final void t(defpackage.vp9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo5.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new vp9(new sl5(this, viewGroup.getContext()));
    }
}
