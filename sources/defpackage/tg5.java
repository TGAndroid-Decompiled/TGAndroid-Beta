package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tg5 extends bh9 {
    public oe2 c;
    public final int d;
    public ArrayList h;
    public ye5 n;
    public final og5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public tg5(oe2 oe2Var, int i, og5 og5Var) {
        this.c = oe2Var;
        this.d = i;
        this.r = og5Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ye5 ye5Var) {
        this.h = arrayList;
        this.n = ye5Var;
    }

    public final void F(ov ovVar, boolean z) {
        this.s = z;
        for (int i = 0; i < ovVar.getChildCount(); i++) {
            View childAt = ovVar.getChildAt(i);
            if (childAt instanceof sg5) {
                sg5 sg5Var = (sg5) childAt;
                if (sg5Var.getVideoParticipant() != null) {
                    sg5Var.b(z);
                }
            }
        }
    }

    public final void G(ch9 ch9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            oe2 oe2Var = this.c;
            if (!oe2Var.b.rtmp_stream) {
                arrayList2.addAll(oe2Var.g);
            }
            arrayList.clear();
            oe2 oe2Var2 = this.c;
            if (!oe2Var2.b.rtmp_stream) {
                arrayList.addAll(oe2Var2.f);
            }
            p88.a(new qg5(this, arrayList4, arrayList3), true).c(this);
            nm.a4(ch9Var);
            return;
        }
        arrayList2.clear();
        oe2 oe2Var3 = this.c;
        if (!oe2Var3.b.rtmp_stream) {
            arrayList2.addAll(oe2Var3.g);
        }
        arrayList.clear();
        oe2 oe2Var4 = this.c;
        if (!oe2Var4.b.rtmp_stream) {
            arrayList.addAll(oe2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        u3c u3cVar;
        pe2 pe2Var;
        sg5 sg5Var = (sg5) ci9Var.a;
        pe2 pe2Var2 = sg5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            pe2Var = (pe2) arrayList.get(i);
            u3cVar = ((pe2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                u3cVar = (u3c) arrayList2.get(i - arrayList.size());
                pe2Var = null;
            } else {
                return;
            }
        }
        sg5Var.e(pe2Var, u3cVar);
        if (pe2Var2 != null && !pe2Var2.equals(pe2Var) && sg5Var.O && sg5Var.getRenderer() != null) {
            sg5Var.b(false);
            if (pe2Var != null) {
                sg5Var.b(true);
            }
        } else if (sg5Var.O) {
            if (sg5Var.getRenderer() == null && pe2Var != null && this.s) {
                sg5Var.b(true);
            } else if (sg5Var.getRenderer() != null && pe2Var == null) {
                sg5Var.b(false);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        return new ci9(new sg5(this, viewGroup.getContext()));
    }
}
