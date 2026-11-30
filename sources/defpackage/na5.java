package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class na5 extends k99 {
    public dd2 c;
    public final int d;
    public ArrayList h;
    public d85 n;
    public final ha5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public na5(dd2 dd2Var, int i, ha5 ha5Var) {
        this.c = dd2Var;
        this.d = i;
        this.r = ha5Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, d85 d85Var) {
        this.h = arrayList;
        this.n = d85Var;
    }

    public final void F(z75 z75Var, boolean z) {
        this.s = z;
        for (int i = 0; i < z75Var.getChildCount(); i++) {
            View childAt = z75Var.getChildAt(i);
            if (childAt instanceof ma5) {
                ma5 ma5Var = (ma5) childAt;
                if (ma5Var.getVideoParticipant() != null) {
                    ma5Var.b(z);
                }
            }
        }
    }

    public final void G(l99 l99Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            dd2 dd2Var = this.c;
            if (!dd2Var.b.rtmp_stream) {
                arrayList2.addAll(dd2Var.g);
            }
            arrayList.clear();
            dd2 dd2Var2 = this.c;
            if (!dd2Var2.b.rtmp_stream) {
                arrayList.addAll(dd2Var2.f);
            }
            zz7.a(new ka5(this, arrayList4, arrayList3), true).c(this);
            gl.W3(l99Var);
            return;
        }
        arrayList2.clear();
        dd2 dd2Var3 = this.c;
        if (!dd2Var3.b.rtmp_stream) {
            arrayList2.addAll(dd2Var3.g);
        }
        arrayList.clear();
        dd2 dd2Var4 = this.c;
        if (!dd2Var4.b.rtmp_stream) {
            arrayList.addAll(dd2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        ed2 ed2Var;
        ma5 ma5Var = (ma5) na9Var.a;
        ed2 ed2Var2 = ma5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            ed2Var = (ed2) arrayList.get(i);
            groupCallParticipant = ((ed2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                ed2Var = null;
            } else {
                return;
            }
        }
        ma5Var.e(ed2Var, groupCallParticipant);
        if (ed2Var2 != null && !ed2Var2.equals(ed2Var) && ma5Var.L && ma5Var.getRenderer() != null) {
            ma5Var.b(false);
            if (ed2Var != null) {
                ma5Var.b(true);
            }
        } else if (ma5Var.L) {
            if (ma5Var.getRenderer() == null && ed2Var != null && this.s) {
                ma5Var.b(true);
            } else if (ma5Var.getRenderer() != null && ed2Var == null) {
                ma5Var.b(false);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        return new na9(new ma5(this, viewGroup.getContext()));
    }
}
