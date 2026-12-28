package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class li5 extends jf9 {
    public ne2 c;
    public final int d;
    public ArrayList f;
    public we5 h;
    public final mg5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public li5(ne2 ne2Var, int i, mg5 mg5Var) {
        this.c = ne2Var;
        this.d = i;
        this.n = mg5Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void E(sg5 sg5Var, boolean z) {
        if (z) {
            if (sg5Var.getRenderer() == null) {
                sg5Var.setRenderer(lh5.c(this.f, this.h, null, null, sg5Var, sg5Var.getParticipant(), this.c, this.n));
            }
        } else if (sg5Var.getRenderer() != null) {
            sg5Var.getRenderer().setTabletGridView(null);
            sg5Var.setRenderer(null);
        }
    }

    public final int F() {
        kf9 kf9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return kf9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return kf9Var.getMeasuredHeight() / 2;
        }
        return (int) (kf9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, we5 we5Var) {
        this.f = arrayList;
        this.h = we5Var;
    }

    public final void H(kf9 kf9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < kf9Var.getChildCount(); i++) {
                View childAt = kf9Var.getChildAt(i);
                if (childAt instanceof sg5) {
                    sg5 sg5Var = (sg5) childAt;
                    if (sg5Var.getParticipant() != null) {
                        E(sg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(kf9 kf9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            s2f.b(new s62(this, arrayList2, (byte) 3), true).c(this);
            nm.a4(kf9Var);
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
    public final void t(defpackage.kg9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li5.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        return new kg9(new gg5(this, viewGroup.getContext()));
    }
}
