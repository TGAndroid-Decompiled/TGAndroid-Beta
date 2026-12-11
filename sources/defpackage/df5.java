package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class df5 extends xe9 {
    public te2 c;
    public final int d;
    public ArrayList h;
    public tc5 n;
    public final xe5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public df5(te2 te2Var, int i, xe5 xe5Var) {
        this.c = te2Var;
        this.d = i;
        this.r = xe5Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, tc5 tc5Var) {
        this.h = arrayList;
        this.n = tc5Var;
    }

    public final void F(pc5 pc5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < pc5Var.getChildCount(); i++) {
            View childAt = pc5Var.getChildAt(i);
            if (childAt instanceof cf5) {
                cf5 cf5Var = (cf5) childAt;
                if (cf5Var.getVideoParticipant() != null) {
                    cf5Var.b(z);
                }
            }
        }
    }

    public final void G(ye9 ye9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            te2 te2Var = this.c;
            if (!te2Var.b.rtmp_stream) {
                arrayList2.addAll(te2Var.g);
            }
            arrayList.clear();
            te2 te2Var2 = this.c;
            if (!te2Var2.b.rtmp_stream) {
                arrayList.addAll(te2Var2.f);
            }
            m58.a(new af5(this, arrayList4, arrayList3), true).c(this);
            am.Y3(ye9Var);
            return;
        }
        arrayList2.clear();
        te2 te2Var3 = this.c;
        if (!te2Var3.b.rtmp_stream) {
            arrayList2.addAll(te2Var3.g);
        }
        arrayList.clear();
        te2 te2Var4 = this.c;
        if (!te2Var4.b.rtmp_stream) {
            arrayList.addAll(te2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        ue2 ue2Var;
        cf5 cf5Var = (cf5) zf9Var.a;
        ue2 ue2Var2 = cf5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            ue2Var = (ue2) arrayList.get(i);
            groupCallParticipant = ((ue2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                ue2Var = null;
            } else {
                return;
            }
        }
        cf5Var.e(ue2Var, groupCallParticipant);
        if (ue2Var2 != null && !ue2Var2.equals(ue2Var) && cf5Var.L && cf5Var.getRenderer() != null) {
            cf5Var.b(false);
            if (ue2Var != null) {
                cf5Var.b(true);
            }
        } else if (cf5Var.L) {
            if (cf5Var.getRenderer() == null && ue2Var != null && this.s) {
                cf5Var.b(true);
            } else if (cf5Var.getRenderer() != null && ue2Var == null) {
                cf5Var.b(false);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new zf9(new cf5(this, viewGroup.getContext()));
    }
}
