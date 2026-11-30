package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rb5 extends qa9 {
    public ed2 c;
    public final int d;
    public ArrayList h;
    public h95 n;
    public final lb5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public rb5(ed2 ed2Var, int i, lb5 lb5Var) {
        this.c = ed2Var;
        this.d = i;
        this.r = lb5Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, h95 h95Var) {
        this.h = arrayList;
        this.n = h95Var;
    }

    public final void F(d95 d95Var, boolean z) {
        this.s = z;
        for (int i = 0; i < d95Var.getChildCount(); i++) {
            View childAt = d95Var.getChildAt(i);
            if (childAt instanceof qb5) {
                qb5 qb5Var = (qb5) childAt;
                if (qb5Var.getVideoParticipant() != null) {
                    qb5Var.b(z);
                }
            }
        }
    }

    public final void G(ra9 ra9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            ed2 ed2Var = this.c;
            if (!ed2Var.b.rtmp_stream) {
                arrayList2.addAll(ed2Var.g);
            }
            arrayList.clear();
            ed2 ed2Var2 = this.c;
            if (!ed2Var2.b.rtmp_stream) {
                arrayList.addAll(ed2Var2.f);
            }
            g18.a(new ob5(this, arrayList4, arrayList3), true).c(this);
            hl.W3(ra9Var);
            return;
        }
        arrayList2.clear();
        ed2 ed2Var3 = this.c;
        if (!ed2Var3.b.rtmp_stream) {
            arrayList2.addAll(ed2Var3.g);
        }
        arrayList.clear();
        ed2 ed2Var4 = this.c;
        if (!ed2Var4.b.rtmp_stream) {
            arrayList.addAll(ed2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        fd2 fd2Var;
        qb5 qb5Var = (qb5) ub9Var.a;
        fd2 fd2Var2 = qb5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            fd2Var = (fd2) arrayList.get(i);
            groupCallParticipant = ((fd2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                fd2Var = null;
            } else {
                return;
            }
        }
        qb5Var.e(fd2Var, groupCallParticipant);
        if (fd2Var2 != null && !fd2Var2.equals(fd2Var) && qb5Var.L && qb5Var.getRenderer() != null) {
            qb5Var.b(false);
            if (fd2Var != null) {
                qb5Var.b(true);
            }
        } else if (qb5Var.L) {
            if (qb5Var.getRenderer() == null && fd2Var != null && this.s) {
                qb5Var.b(true);
            } else if (qb5Var.getRenderer() != null && fd2Var == null) {
                qb5Var.b(false);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ub9(new qb5(this, viewGroup.getContext()));
    }
}
