package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ag5 extends cg9 {
    public ze2 c;
    public final int d;
    public ArrayList h;
    public qd5 n;
    public final uf5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public ag5(ze2 ze2Var, int i, uf5 uf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.r = uf5Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, qd5 qd5Var) {
        this.h = arrayList;
        this.n = qd5Var;
    }

    public final void F(md5 md5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < md5Var.getChildCount(); i++) {
            View childAt = md5Var.getChildAt(i);
            if (childAt instanceof zf5) {
                zf5 zf5Var = (zf5) childAt;
                if (zf5Var.getVideoParticipant() != null) {
                    zf5Var.b(z);
                }
            }
        }
    }

    public final void G(dg9 dg9Var, boolean z) {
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
            q68.a(new xf5(this, arrayList4, arrayList3), true).c(this);
            bm.Y3(dg9Var);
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
    public final void t(eh9 eh9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        af2 af2Var;
        zf5 zf5Var = (zf5) eh9Var.a;
        af2 af2Var2 = zf5Var.f;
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
        zf5Var.e(af2Var, groupCallParticipant);
        if (af2Var2 != null && !af2Var2.equals(af2Var) && zf5Var.L && zf5Var.getRenderer() != null) {
            zf5Var.b(false);
            if (af2Var != null) {
                zf5Var.b(true);
            }
        } else if (zf5Var.L) {
            if (zf5Var.getRenderer() == null && af2Var != null && this.s) {
                zf5Var.b(true);
            } else if (zf5Var.getRenderer() != null && af2Var == null) {
                zf5Var.b(false);
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new eh9(new zf5(this, viewGroup.getContext()));
    }
}
