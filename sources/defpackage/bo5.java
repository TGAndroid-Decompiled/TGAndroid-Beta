package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bo5 extends tn9 {
    public dh2 c;
    public final int d;
    public ArrayList f;
    public pj5 h;
    public final ul5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public bo5(dh2 dh2Var, int i, ul5 ul5Var) {
        this.c = dh2Var;
        this.d = i;
        this.n = ul5Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void E(bm5 bm5Var, boolean z) {
        if (z) {
            if (bm5Var.getRenderer() == null) {
                bm5Var.setRenderer(um5.c(this.f, this.h, null, null, bm5Var, bm5Var.getParticipant(), this.c, this.n));
            }
        } else if (bm5Var.getRenderer() != null) {
            bm5Var.getRenderer().setTabletGridView(null);
            bm5Var.setRenderer(null);
        }
    }

    public final int F() {
        un9 un9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return un9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return un9Var.getMeasuredHeight() / 2;
        }
        return (int) (un9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, pj5 pj5Var) {
        this.f = arrayList;
        this.h = pj5Var;
    }

    public final void H(un9 un9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                View childAt = un9Var.getChildAt(i);
                if (childAt instanceof bm5) {
                    bm5 bm5Var = (bm5) childAt;
                    if (bm5Var.getParticipant() != null) {
                        E(bm5Var, z);
                    }
                }
            }
        }
    }

    public final void I(un9 un9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            wd8.a(new x82(this, arrayList2, (byte) 4), true).c(this);
            cn.Z3(un9Var);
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
    public final void t(defpackage.vo9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo5.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new ol5(this, viewGroup.getContext()));
    }
}
