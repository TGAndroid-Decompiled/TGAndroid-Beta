package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qc5 extends sb9 {
    public yd2 c;
    public final int d;
    public ArrayList h;
    public fa5 n;
    public final jc5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public qc5(yd2 yd2Var, int i, jc5 jc5Var) {
        this.c = yd2Var;
        this.d = i;
        this.r = jc5Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, fa5 fa5Var) {
        this.h = arrayList;
        this.n = fa5Var;
    }

    public final void F(ba5 ba5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < ba5Var.getChildCount(); i++) {
            View childAt = ba5Var.getChildAt(i);
            if (childAt instanceof pc5) {
                pc5 pc5Var = (pc5) childAt;
                if (pc5Var.getVideoParticipant() != null) {
                    pc5Var.b(z);
                }
            }
        }
    }

    public final void G(tb9 tb9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            yd2 yd2Var = this.c;
            if (!yd2Var.b.rtmp_stream) {
                arrayList2.addAll(yd2Var.g);
            }
            arrayList.clear();
            yd2 yd2Var2 = this.c;
            if (!yd2Var2.b.rtmp_stream) {
                arrayList.addAll(yd2Var2.f);
            }
            k28.a(new nc5(this, arrayList4, arrayList3), true).c(this);
            gl.W3(tb9Var);
            return;
        }
        arrayList2.clear();
        yd2 yd2Var3 = this.c;
        if (!yd2Var3.b.rtmp_stream) {
            arrayList2.addAll(yd2Var3.g);
        }
        arrayList.clear();
        yd2 yd2Var4 = this.c;
        if (!yd2Var4.b.rtmp_stream) {
            arrayList.addAll(yd2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        zd2 zd2Var;
        pc5 pc5Var = (pc5) yc9Var.a;
        zd2 zd2Var2 = pc5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            zd2Var = (zd2) arrayList.get(i);
            groupCallParticipant = ((zd2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                zd2Var = null;
            } else {
                return;
            }
        }
        pc5Var.e(zd2Var, groupCallParticipant);
        if (zd2Var2 != null && !zd2Var2.equals(zd2Var) && pc5Var.L && pc5Var.getRenderer() != null) {
            pc5Var.b(false);
            if (zd2Var != null) {
                pc5Var.b(true);
            }
        } else if (pc5Var.L) {
            if (pc5Var.getRenderer() == null && zd2Var != null && this.s) {
                pc5Var.b(true);
            } else if (pc5Var.getRenderer() != null && zd2Var == null) {
                pc5Var.b(false);
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new yc9(new pc5(this, viewGroup.getContext()));
    }
}
