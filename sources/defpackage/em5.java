package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class em5 extends to9 {
    public fh2 c;
    public final int d;
    public ArrayList h;
    public tj5 n;
    public final yl5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public em5(fh2 fh2Var, int i, yl5 yl5Var) {
        this.c = fh2Var;
        this.d = i;
        this.r = yl5Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, tj5 tj5Var) {
        this.h = arrayList;
        this.n = tj5Var;
    }

    public final void F(pj5 pj5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < pj5Var.getChildCount(); i++) {
            View childAt = pj5Var.getChildAt(i);
            if (childAt instanceof dm5) {
                dm5 dm5Var = (dm5) childAt;
                if (dm5Var.getVideoParticipant() != null) {
                    dm5Var.b(z);
                }
            }
        }
    }

    public final void G(uo9 uo9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            fh2 fh2Var = this.c;
            if (!fh2Var.b.rtmp_stream) {
                arrayList2.addAll(fh2Var.g);
            }
            arrayList.clear();
            fh2 fh2Var2 = this.c;
            if (!fh2Var2.b.rtmp_stream) {
                arrayList.addAll(fh2Var2.f);
            }
            v28.a(new bm5(this, arrayList4, arrayList3), true).c(this);
            cn.Z3(uo9Var);
            return;
        }
        arrayList2.clear();
        fh2 fh2Var3 = this.c;
        if (!fh2Var3.b.rtmp_stream) {
            arrayList2.addAll(fh2Var3.g);
        }
        arrayList.clear();
        fh2 fh2Var4 = this.c;
        if (!fh2Var4.b.rtmp_stream) {
            arrayList.addAll(fh2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        gh2 gh2Var;
        dm5 dm5Var = (dm5) vp9Var.a;
        gh2 gh2Var2 = dm5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            gh2Var = (gh2) arrayList.get(i);
            groupCallParticipant = ((gh2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                gh2Var = null;
            } else {
                return;
            }
        }
        dm5Var.e(gh2Var, groupCallParticipant);
        if (gh2Var2 != null && !gh2Var2.equals(gh2Var) && dm5Var.O && dm5Var.getRenderer() != null) {
            dm5Var.b(false);
            if (gh2Var != null) {
                dm5Var.b(true);
            }
        } else if (dm5Var.O) {
            if (dm5Var.getRenderer() == null && gh2Var != null && this.s) {
                dm5Var.b(true);
            } else if (dm5Var.getRenderer() != null && gh2Var == null) {
                dm5Var.b(false);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new vp9(new dm5(this, viewGroup.getContext()));
    }
}
