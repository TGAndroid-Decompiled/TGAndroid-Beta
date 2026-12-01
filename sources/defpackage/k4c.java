package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class k4c extends ka {
    public final t4c d;

    public k4c(t4c t4cVar) {
        this.d = t4cVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        return ((l4c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.vc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4c.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        t4c t4cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                j4c j4cVar = new j4c(this, t4cVar.getParentActivity());
                t4cVar.F0 = j4cVar;
                return new vc9(j4cVar);
            }
            rm4 rm4Var = new rm4(viewGroup.getContext(), null);
            rm4Var.setViewType(24);
            rm4Var.setIsSingleCell(true);
            rm4Var.x = true;
            return new vc9(rm4Var);
        }
        q4c q4cVar = new q4c(t4cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) t4cVar).currentAccount;
            boolean x = lgc.x(fg7.s1(i2).X1(Long.valueOf(-t4cVar.a)));
            q4cVar.setForumIcon(qq4.e(nq4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            q4cVar.setTitleOverride(ue6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            q4cVar.setCustomMessage(ue6.M0(i4, null));
        }
        z = ((e) t4cVar).inPreviewMode;
        q4cVar.l0 = z;
        q4cVar.setArchivedPullAnimation(t4cVar.x);
        return new vc9(q4cVar);
    }
}
