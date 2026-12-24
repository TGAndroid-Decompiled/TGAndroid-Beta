package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pg5 extends ai9 {
    public ze2 c;
    public final int d;
    public ArrayList h;
    public de5 n;
    public final jg5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public pg5(ze2 ze2Var, int i, jg5 jg5Var) {
        this.c = ze2Var;
        this.d = i;
        this.r = jg5Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, de5 de5Var) {
        this.h = arrayList;
        this.n = de5Var;
    }

    public final void F(zd5 zd5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < zd5Var.getChildCount(); i++) {
            View childAt = zd5Var.getChildAt(i);
            if (childAt instanceof og5) {
                og5 og5Var = (og5) childAt;
                if (og5Var.getVideoParticipant() != null) {
                    og5Var.b(z);
                }
            }
        }
    }

    public final void G(bi9 bi9Var, boolean z) {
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
            kw7.a(new mg5(this, arrayList4, arrayList3), true).c(this);
            bm.Z3(bi9Var);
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
    public final void t(cj9 cj9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        af2 af2Var;
        og5 og5Var = (og5) cj9Var.a;
        af2 af2Var2 = og5Var.f;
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
        og5Var.e(af2Var, groupCallParticipant);
        if (af2Var2 != null && !af2Var2.equals(af2Var) && og5Var.L && og5Var.getRenderer() != null) {
            og5Var.b(false);
            if (af2Var != null) {
                og5Var.b(true);
            }
        } else if (og5Var.L) {
            if (og5Var.getRenderer() == null && af2Var != null && this.s) {
                og5Var.b(true);
            } else if (og5Var.getRenderer() != null && af2Var == null) {
                og5Var.b(false);
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new og5(this, viewGroup.getContext()));
    }
}
