package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class d7c extends na {
    public final l7c d;

    public d7c(l7c l7cVar) {
        this.d = l7cVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        return ((e7c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.ef9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        l7c l7cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                c7c c7cVar = new c7c(this, l7cVar.getParentActivity());
                l7cVar.F0 = c7cVar;
                return new ef9(c7cVar);
            }
            wn4 wn4Var = new wn4(viewGroup.getContext(), null);
            wn4Var.setViewType(24);
            wn4Var.setIsSingleCell(true);
            wn4Var.x = true;
            return new ef9(wn4Var);
        }
        i7c i7cVar = new i7c(l7cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) l7cVar).currentAccount;
            boolean x = ijc.x(qh7.s1(i2).X1(Long.valueOf(-l7cVar.a)));
            i7cVar.setForumIcon(vr4.e(sr4.k[0], ""));
            if (!x) {
                i3 = 2131753052;
            } else {
                i3 = 2131753054;
            }
            i7cVar.setTitleOverride(fg6.M0(i3, null));
            if (!x) {
                i4 = 2131753053;
            } else {
                i4 = 2131753055;
            }
            i7cVar.setCustomMessage(fg6.M0(i4, null));
        }
        z = ((e) l7cVar).inPreviewMode;
        i7cVar.k0 = z;
        i7cVar.setArchivedPullAnimation(l7cVar.x);
        return new ef9(i7cVar);
    }
}
