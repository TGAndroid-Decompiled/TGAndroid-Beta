package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class td5 extends sd9 {
    public le2 c;
    public final int d;
    public ArrayList h;
    public ib5 n;
    public final nd5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public td5(le2 le2Var, int i, nd5 nd5Var) {
        this.c = le2Var;
        this.d = i;
        this.r = nd5Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ib5 ib5Var) {
        this.h = arrayList;
        this.n = ib5Var;
    }

    public final void F(eb5 eb5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < eb5Var.getChildCount(); i++) {
            View childAt = eb5Var.getChildAt(i);
            if (childAt instanceof sd5) {
                sd5 sd5Var = (sd5) childAt;
                if (sd5Var.getVideoParticipant() != null) {
                    sd5Var.b(z);
                }
            }
        }
    }

    public final void G(td9 td9Var, boolean z) {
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
            j48.a(new qd5(this, arrayList4, arrayList3), true).c(this);
            pl.X3(td9Var);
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
    public final void t(ue9 ue9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        me2 me2Var;
        sd5 sd5Var = (sd5) ue9Var.a;
        me2 me2Var2 = sd5Var.f;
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
        sd5Var.e(me2Var, groupCallParticipant);
        if (me2Var2 != null && !me2Var2.equals(me2Var) && sd5Var.L && sd5Var.getRenderer() != null) {
            sd5Var.b(false);
            if (me2Var != null) {
                sd5Var.b(true);
            }
        } else if (sd5Var.L) {
            if (sd5Var.getRenderer() == null && me2Var != null && this.s) {
                sd5Var.b(true);
            } else if (sd5Var.getRenderer() != null && me2Var == null) {
                sd5Var.b(false);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new sd5(this, viewGroup.getContext()));
    }
}
