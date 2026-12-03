package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jd5 extends kc9 {
    public le2 c;
    public final int d;
    public ArrayList h;
    public ya5 n;
    public final dd5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public jd5(le2 le2Var, int i, dd5 dd5Var) {
        this.c = le2Var;
        this.d = i;
        this.r = dd5Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ya5 ya5Var) {
        this.h = arrayList;
        this.n = ya5Var;
    }

    public final void F(ua5 ua5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < ua5Var.getChildCount(); i++) {
            View childAt = ua5Var.getChildAt(i);
            if (childAt instanceof id5) {
                id5 id5Var = (id5) childAt;
                if (id5Var.getVideoParticipant() != null) {
                    id5Var.b(z);
                }
            }
        }
    }

    public final void G(lc9 lc9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            le2 le2Var = this.c;
            if (!le2Var.b.rtmp_stream) {
                arrayList2.addAll(le2Var.g);
            }
            arrayList.clear();
            le2 le2Var2 = this.c;
            if (!le2Var2.b.rtmp_stream) {
                arrayList.addAll(le2Var2.f);
            }
            a38.a(new gd5(this, arrayList4, arrayList3), true).c(this);
            ol.W3(lc9Var);
            return;
        }
        arrayList2.clear();
        le2 le2Var3 = this.c;
        if (!le2Var3.b.rtmp_stream) {
            arrayList2.addAll(le2Var3.g);
        }
        arrayList.clear();
        le2 le2Var4 = this.c;
        if (!le2Var4.b.rtmp_stream) {
            arrayList.addAll(le2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        me2 me2Var;
        id5 id5Var = (id5) od9Var.a;
        me2 me2Var2 = id5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            me2Var = (me2) arrayList.get(i);
            groupCallParticipant = ((me2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                me2Var = null;
            } else {
                return;
            }
        }
        id5Var.e(me2Var, groupCallParticipant);
        if (me2Var2 != null && !me2Var2.equals(me2Var) && id5Var.L && id5Var.getRenderer() != null) {
            id5Var.b(false);
            if (me2Var != null) {
                id5Var.b(true);
            }
        } else if (id5Var.L) {
            if (id5Var.getRenderer() == null && me2Var != null && this.s) {
                id5Var.b(true);
            } else if (id5Var.getRenderer() != null && me2Var == null) {
                id5Var.b(false);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        return new od9(new id5(this, viewGroup.getContext()));
    }
}
