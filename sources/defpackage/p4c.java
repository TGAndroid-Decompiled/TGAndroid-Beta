package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class p4c extends ka {
    public final y4c d;

    public p4c(y4c y4cVar) {
        this.d = y4cVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        return ((q4c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.zc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4c.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        y4c y4cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                o4c o4cVar = new o4c(this, y4cVar.getParentActivity());
                y4cVar.F0 = o4cVar;
                return new zc9(o4cVar);
            }
            rm4 rm4Var = new rm4(viewGroup.getContext(), null);
            rm4Var.setViewType(24);
            rm4Var.setIsSingleCell(true);
            rm4Var.x = true;
            return new zc9(rm4Var);
        }
        v4c v4cVar = new v4c(y4cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) y4cVar).currentAccount;
            boolean x = rgc.x(fg7.s1(i2).X1(Long.valueOf(-y4cVar.a)));
            v4cVar.setForumIcon(qq4.e(nq4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            v4cVar.setTitleOverride(ue6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            v4cVar.setCustomMessage(ue6.M0(i4, null));
        }
        z = ((e) y4cVar).inPreviewMode;
        v4cVar.l0 = z;
        v4cVar.setArchivedPullAnimation(y4cVar.x);
        return new zc9(v4cVar);
    }
}
