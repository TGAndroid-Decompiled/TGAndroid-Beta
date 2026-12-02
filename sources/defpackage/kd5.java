package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kd5 extends lc9 {
    public le2 c;
    public final int d;
    public ArrayList h;
    public za5 n;
    public final ed5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public kd5(le2 le2Var, int i, ed5 ed5Var) {
        this.c = le2Var;
        this.d = i;
        this.r = ed5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, za5 za5Var) {
        this.h = arrayList;
        this.n = za5Var;
    }

    public final void F(va5 va5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < va5Var.getChildCount(); i++) {
            View childAt = va5Var.getChildAt(i);
            if (childAt instanceof jd5) {
                jd5 jd5Var = (jd5) childAt;
                if (jd5Var.getVideoParticipant() != null) {
                    jd5Var.b(z);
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
            le2 le2Var = this.c;
            if (!le2Var.b.rtmp_stream) {
                arrayList2.addAll(le2Var.g);
            }
            arrayList.clear();
            le2 le2Var2 = this.c;
            if (!le2Var2.b.rtmp_stream) {
                arrayList.addAll(le2Var2.f);
            }
            b38.a(new hd5(this, arrayList4, arrayList3), true).c(this);
            ol.W3(mc9Var);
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
    public final void t(pd9 pd9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        me2 me2Var;
        jd5 jd5Var = (jd5) pd9Var.a;
        me2 me2Var2 = jd5Var.f;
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
        jd5Var.e(me2Var, groupCallParticipant);
        if (me2Var2 != null && !me2Var2.equals(me2Var) && jd5Var.L && jd5Var.getRenderer() != null) {
            jd5Var.b(false);
            if (me2Var != null) {
                jd5Var.b(true);
            }
        } else if (jd5Var.L) {
            if (jd5Var.getRenderer() == null && me2Var != null && this.s) {
                jd5Var.b(true);
            } else if (jd5Var.getRenderer() != null && me2Var == null) {
                jd5Var.b(false);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new jd5(this, viewGroup.getContext()));
    }
}
