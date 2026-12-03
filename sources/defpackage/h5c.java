package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class h5c extends la {
    public final q5c d;

    public h5c(q5c q5cVar) {
        this.d = q5cVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        return ((i5c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.od9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h5c.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        q5c q5cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                g5c g5cVar = new g5c(this, q5cVar.getParentActivity());
                q5cVar.F0 = g5cVar;
                return new od9(g5cVar);
            }
            kn4 kn4Var = new kn4(viewGroup.getContext(), null);
            kn4Var.setViewType(24);
            kn4Var.setIsSingleCell(true);
            kn4Var.x = true;
            return new od9(kn4Var);
        }
        n5c n5cVar = new n5c(q5cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) q5cVar).currentAccount;
            boolean x = lhc.x(yg7.s1(i2).X1(Long.valueOf(-q5cVar.a)));
            n5cVar.setForumIcon(jr4.e(gr4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            n5cVar.setTitleOverride(of6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            n5cVar.setCustomMessage(of6.M0(i4, null));
        }
        z = ((e) q5cVar).inPreviewMode;
        n5cVar.l0 = z;
        n5cVar.setArchivedPullAnimation(q5cVar.x);
        return new od9(n5cVar);
    }
}
