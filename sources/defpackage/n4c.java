package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class n4c extends ka {
    public final w4c d;

    public n4c(w4c w4cVar) {
        this.d = w4cVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 0 && i != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((o4c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.yc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4c.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        w4c w4cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                m4c m4cVar = new m4c(this, w4cVar.getParentActivity());
                w4cVar.F0 = m4cVar;
                return new yc9(m4cVar);
            }
            sm4 sm4Var = new sm4(viewGroup.getContext(), null);
            sm4Var.setViewType(24);
            sm4Var.setIsSingleCell(true);
            sm4Var.x = true;
            return new yc9(sm4Var);
        }
        t4c t4cVar = new t4c(w4cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) w4cVar).currentAccount;
            boolean x = ogc.x(fg7.s1(i2).X1(Long.valueOf(-w4cVar.a)));
            t4cVar.setForumIcon(rq4.e(oq4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            t4cVar.setTitleOverride(ve6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            t4cVar.setCustomMessage(ve6.M0(i4, null));
        }
        z = ((e) w4cVar).inPreviewMode;
        t4cVar.l0 = z;
        t4cVar.setArchivedPullAnimation(w4cVar.x);
        return new yc9(t4cVar);
    }
}
