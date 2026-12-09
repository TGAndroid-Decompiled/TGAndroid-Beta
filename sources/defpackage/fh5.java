package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fh5 extends gf9 {
    public ue2 c;
    public final int d;
    public ArrayList f;
    public tc5 h;
    public final xe5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fh5(ue2 ue2Var, int i, xe5 xe5Var) {
        this.c = ue2Var;
        this.d = i;
        this.n = xe5Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    public final void E(ef5 ef5Var, boolean z) {
        if (z) {
            if (ef5Var.getRenderer() == null) {
                ef5Var.setRenderer(yf5.c(this.f, this.h, null, null, ef5Var, ef5Var.getParticipant(), this.c, this.n));
            }
        } else if (ef5Var.getRenderer() != null) {
            ef5Var.getRenderer().setTabletGridView(null);
            ef5Var.setRenderer(null);
        }
    }

    public final int F() {
        hf9 hf9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return hf9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return hf9Var.getMeasuredHeight() / 2;
        }
        return (int) (hf9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, tc5 tc5Var) {
        this.f = arrayList;
        this.h = tc5Var;
    }

    public final void H(hf9 hf9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < hf9Var.getChildCount(); i++) {
                View childAt = hf9Var.getChildAt(i);
                if (childAt instanceof ef5) {
                    ef5 ef5Var = (ef5) childAt;
                    if (ef5Var.getParticipant() != null) {
                        E(ef5Var, z);
                    }
                }
            }
        }
    }

    public final void I(hf9 hf9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            x58.a(new d72(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(hf9Var);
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
    public final void t(defpackage.ig9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh5.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new ig9(new re5(this, viewGroup.getContext()));
    }
}
