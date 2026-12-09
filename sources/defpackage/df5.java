package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class df5 extends gf9 {
    public ue2 c;
    public final int d;
    public ArrayList h;
    public tc5 n;
    public final xe5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public df5(ue2 ue2Var, int i, xe5 xe5Var) {
        this.c = ue2Var;
        this.d = i;
        this.r = xe5Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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

    public final void G(hf9 hf9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            ue2 ue2Var = this.c;
            if (!ue2Var.b.rtmp_stream) {
                arrayList2.addAll(ue2Var.g);
            }
            arrayList.clear();
            ue2 ue2Var2 = this.c;
            if (!ue2Var2.b.rtmp_stream) {
                arrayList.addAll(ue2Var2.f);
            }
            x58.a(new af5(this, arrayList4, arrayList3), true).c(this);
            bm.Y3(hf9Var);
            return;
        }
        arrayList2.clear();
        ue2 ue2Var3 = this.c;
        if (!ue2Var3.b.rtmp_stream) {
            arrayList2.addAll(ue2Var3.g);
        }
        arrayList.clear();
        ue2 ue2Var4 = this.c;
        if (!ue2Var4.b.rtmp_stream) {
            arrayList.addAll(ue2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        ve2 ve2Var;
        cf5 cf5Var = (cf5) ig9Var.a;
        ve2 ve2Var2 = cf5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            ve2Var = (ve2) arrayList.get(i);
            groupCallParticipant = ((ve2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                ve2Var = null;
            } else {
                return;
            }
        }
        cf5Var.e(ve2Var, groupCallParticipant);
        if (ve2Var2 != null && !ve2Var2.equals(ve2Var) && cf5Var.L && cf5Var.getRenderer() != null) {
            cf5Var.b(false);
            if (ve2Var != null) {
                cf5Var.b(true);
            }
        } else if (cf5Var.L) {
            if (cf5Var.getRenderer() == null && ve2Var != null && this.s) {
                cf5Var.b(true);
            } else if (cf5Var.getRenderer() != null && ve2Var == null) {
                cf5Var.b(false);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new ig9(new cf5(this, viewGroup.getContext()));
    }
}
