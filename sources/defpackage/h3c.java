package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class h3c extends la {
    public final r3c d;

    public h3c(r3c r3cVar) {
        this.d = r3cVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        return ((i3c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.ub9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3c.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        r3c r3cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                g3c g3cVar = new g3c(this, r3cVar.getParentActivity());
                r3cVar.F0 = g3cVar;
                return new ub9(g3cVar);
            }
            ul4 ul4Var = new ul4(viewGroup.getContext(), null);
            ul4Var.setViewType(24);
            ul4Var.setIsSingleCell(true);
            ul4Var.x = true;
            return new ub9(ul4Var);
        }
        n3c n3cVar = new n3c(r3cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) r3cVar).currentAccount;
            boolean x = jfc.x(ef7.s1(i2).X1(Long.valueOf(-r3cVar.a)));
            n3cVar.setForumIcon(up4.e(rp4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            n3cVar.setTitleOverride(xd6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            n3cVar.setCustomMessage(xd6.M0(i4, null));
        }
        z = ((e) r3cVar).inPreviewMode;
        n3cVar.l0 = z;
        n3cVar.setArchivedPullAnimation(r3cVar.x);
        return new ub9(n3cVar);
    }
}
