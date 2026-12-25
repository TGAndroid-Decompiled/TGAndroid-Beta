package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class am5 extends tn9 {
    public dh2 c;
    public final int d;
    public ArrayList h;
    public pj5 n;
    public final ul5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public am5(dh2 dh2Var, int i, ul5 ul5Var) {
        this.c = dh2Var;
        this.d = i;
        this.r = ul5Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, pj5 pj5Var) {
        this.h = arrayList;
        this.n = pj5Var;
    }

    public final void F(lj5 lj5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < lj5Var.getChildCount(); i++) {
            View childAt = lj5Var.getChildAt(i);
            if (childAt instanceof zl5) {
                zl5 zl5Var = (zl5) childAt;
                if (zl5Var.getVideoParticipant() != null) {
                    zl5Var.b(z);
                }
            }
        }
    }

    public final void G(un9 un9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            dh2 dh2Var = this.c;
            if (!dh2Var.b.rtmp_stream) {
                arrayList2.addAll(dh2Var.g);
            }
            arrayList.clear();
            dh2 dh2Var2 = this.c;
            if (!dh2Var2.b.rtmp_stream) {
                arrayList.addAll(dh2Var2.f);
            }
            wd8.a(new xl5(this, arrayList4, arrayList3), true).c(this);
            cn.Z3(un9Var);
            return;
        }
        arrayList2.clear();
        dh2 dh2Var3 = this.c;
        if (!dh2Var3.b.rtmp_stream) {
            arrayList2.addAll(dh2Var3.g);
        }
        arrayList.clear();
        dh2 dh2Var4 = this.c;
        if (!dh2Var4.b.rtmp_stream) {
            arrayList.addAll(dh2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        eh2 eh2Var;
        zl5 zl5Var = (zl5) vo9Var.a;
        eh2 eh2Var2 = zl5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            eh2Var = (eh2) arrayList.get(i);
            groupCallParticipant = ((eh2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                eh2Var = null;
            } else {
                return;
            }
        }
        zl5Var.e(eh2Var, groupCallParticipant);
        if (eh2Var2 != null && !eh2Var2.equals(eh2Var) && zl5Var.O && zl5Var.getRenderer() != null) {
            zl5Var.b(false);
            if (eh2Var != null) {
                zl5Var.b(true);
            }
        } else if (zl5Var.O) {
            if (zl5Var.getRenderer() == null && eh2Var != null && this.s) {
                zl5Var.b(true);
            } else if (zl5Var.getRenderer() != null && eh2Var == null) {
                zl5Var.b(false);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new zl5(this, viewGroup.getContext()));
    }
}
