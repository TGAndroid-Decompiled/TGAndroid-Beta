package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dg5 extends fg9 {
    public ze2 c;
    public final int d;
    public ArrayList h;
    public td5 n;
    public final xf5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public dg5(ze2 ze2Var, int i, xf5 xf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.r = xf5Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, td5 td5Var) {
        this.h = arrayList;
        this.n = td5Var;
    }

    public final void F(pd5 pd5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < pd5Var.getChildCount(); i++) {
            View childAt = pd5Var.getChildAt(i);
            if (childAt instanceof cg5) {
                cg5 cg5Var = (cg5) childAt;
                if (cg5Var.getVideoParticipant() != null) {
                    cg5Var.b(z);
                }
            }
        }
    }

    public final void G(gg9 gg9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            ze2 ze2Var = this.c;
            if (!ze2Var.b.rtmp_stream) {
                arrayList2.addAll(ze2Var.g);
            }
            arrayList.clear();
            ze2 ze2Var2 = this.c;
            if (!ze2Var2.b.rtmp_stream) {
                arrayList.addAll(ze2Var2.f);
            }
            t68.a(new ag5(this, arrayList4, arrayList3), true).c(this);
            bm.Y3(gg9Var);
            return;
        }
        arrayList2.clear();
        ze2 ze2Var3 = this.c;
        if (!ze2Var3.b.rtmp_stream) {
            arrayList2.addAll(ze2Var3.g);
        }
        arrayList.clear();
        ze2 ze2Var4 = this.c;
        if (!ze2Var4.b.rtmp_stream) {
            arrayList.addAll(ze2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        af2 af2Var;
        cg5 cg5Var = (cg5) hh9Var.a;
        af2 af2Var2 = cg5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            af2Var = (af2) arrayList.get(i);
            groupCallParticipant = ((af2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                af2Var = null;
            } else {
                return;
            }
        }
        cg5Var.e(af2Var, groupCallParticipant);
        if (af2Var2 != null && !af2Var2.equals(af2Var) && cg5Var.L && cg5Var.getRenderer() != null) {
            cg5Var.b(false);
            if (af2Var != null) {
                cg5Var.b(true);
            }
        } else if (cg5Var.L) {
            if (cg5Var.getRenderer() == null && af2Var != null && this.s) {
                cg5Var.b(true);
            } else if (cg5Var.getRenderer() != null && af2Var == null) {
                cg5Var.b(false);
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new hh9(new cg5(this, viewGroup.getContext()));
    }
}
