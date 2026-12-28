package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rg5 extends jf9 {
    public ne2 c;
    public final int d;
    public ArrayList h;
    public we5 n;
    public final mg5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public rg5(ne2 ne2Var, int i, mg5 mg5Var) {
        this.c = ne2Var;
        this.d = i;
        this.r = mg5Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, we5 we5Var) {
        this.h = arrayList;
        this.n = we5Var;
    }

    public final void F(ov ovVar, boolean z) {
        this.s = z;
        for (int i = 0; i < ovVar.getChildCount(); i++) {
            View childAt = ovVar.getChildAt(i);
            if (childAt instanceof qg5) {
                qg5 qg5Var = (qg5) childAt;
                if (qg5Var.getVideoParticipant() != null) {
                    qg5Var.b(z);
                }
            }
        }
    }

    public final void G(kf9 kf9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            ne2 ne2Var = this.c;
            if (!ne2Var.b.rtmp_stream) {
                arrayList2.addAll(ne2Var.g);
            }
            arrayList.clear();
            ne2 ne2Var2 = this.c;
            if (!ne2Var2.b.rtmp_stream) {
                arrayList.addAll(ne2Var2.f);
            }
            s2f.b(new og5(this, arrayList4, arrayList3), true).c(this);
            nm.a4(kf9Var);
            return;
        }
        arrayList2.clear();
        ne2 ne2Var3 = this.c;
        if (!ne2Var3.b.rtmp_stream) {
            arrayList2.addAll(ne2Var3.g);
        }
        arrayList.clear();
        ne2 ne2Var4 = this.c;
        if (!ne2Var4.b.rtmp_stream) {
            arrayList.addAll(ne2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        d1c d1cVar;
        oe2 oe2Var;
        qg5 qg5Var = (qg5) kg9Var.a;
        oe2 oe2Var2 = qg5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            oe2Var = (oe2) arrayList.get(i);
            d1cVar = ((oe2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                d1cVar = (d1c) arrayList2.get(i - arrayList.size());
                oe2Var = null;
            } else {
                return;
            }
        }
        qg5Var.e(oe2Var, d1cVar);
        if (oe2Var2 != null && !oe2Var2.equals(oe2Var) && qg5Var.O && qg5Var.getRenderer() != null) {
            qg5Var.b(false);
            if (oe2Var != null) {
                qg5Var.b(true);
            }
        } else if (qg5Var.O) {
            if (qg5Var.getRenderer() == null && oe2Var != null && this.s) {
                qg5Var.b(true);
            } else if (qg5Var.getRenderer() != null && oe2Var == null) {
                qg5Var.b(false);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        return new kg9(new qg5(this, viewGroup.getContext()));
    }
}
