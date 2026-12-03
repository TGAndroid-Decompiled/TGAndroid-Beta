package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ld5 extends lc9 {
    public me2 c;
    public final int d;
    public ArrayList h;
    public ab5 n;
    public final fd5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public ld5(me2 me2Var, int i, fd5 fd5Var) {
        this.c = me2Var;
        this.d = i;
        this.r = fd5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ab5 ab5Var) {
        this.h = arrayList;
        this.n = ab5Var;
    }

    public final void F(wa5 wa5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < wa5Var.getChildCount(); i++) {
            View childAt = wa5Var.getChildAt(i);
            if (childAt instanceof kd5) {
                kd5 kd5Var = (kd5) childAt;
                if (kd5Var.getVideoParticipant() != null) {
                    kd5Var.b(z);
                }
            }
        }
    }

    public final void G(mc9 mc9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            me2 me2Var = this.c;
            if (!me2Var.b.rtmp_stream) {
                arrayList2.addAll(me2Var.g);
            }
            arrayList.clear();
            me2 me2Var2 = this.c;
            if (!me2Var2.b.rtmp_stream) {
                arrayList.addAll(me2Var2.f);
            }
            b38.a(new id5(this, arrayList4, arrayList3), true).c(this);
            pl.X3(mc9Var);
            return;
        }
        arrayList2.clear();
        me2 me2Var3 = this.c;
        if (!me2Var3.b.rtmp_stream) {
            arrayList2.addAll(me2Var3.g);
        }
        arrayList.clear();
        me2 me2Var4 = this.c;
        if (!me2Var4.b.rtmp_stream) {
            arrayList.addAll(me2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        ne2 ne2Var;
        kd5 kd5Var = (kd5) pd9Var.a;
        ne2 ne2Var2 = kd5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            ne2Var = (ne2) arrayList.get(i);
            groupCallParticipant = ((ne2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                ne2Var = null;
            } else {
                return;
            }
        }
        kd5Var.e(ne2Var, groupCallParticipant);
        if (ne2Var2 != null && !ne2Var2.equals(ne2Var) && kd5Var.L && kd5Var.getRenderer() != null) {
            kd5Var.b(false);
            if (ne2Var != null) {
                kd5Var.b(true);
            }
        } else if (kd5Var.L) {
            if (kd5Var.getRenderer() == null && ne2Var != null && this.s) {
                kd5Var.b(true);
            } else if (kd5Var.getRenderer() != null && ne2Var == null) {
                kd5Var.b(false);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new kd5(this, viewGroup.getContext()));
    }
}
