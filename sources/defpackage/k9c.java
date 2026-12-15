package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class k9c extends oa {
    public final s9c d;

    public k9c(s9c s9cVar) {
        this.d = s9cVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        return ((l9c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.bh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9c.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        s9c s9cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                j9c j9cVar = new j9c(this, s9cVar.getParentActivity());
                s9cVar.F0 = j9cVar;
                return new bh9(j9cVar);
            }
            oo4 oo4Var = new oo4(viewGroup.getContext(), null);
            oo4Var.setViewType(24);
            oo4Var.setIsSingleCell(true);
            oo4Var.x = true;
            return new bh9(oo4Var);
        }
        p9c p9cVar = new p9c(s9cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) s9cVar).currentAccount;
            boolean x = klc.x(ij7.s1(i2).X1(Long.valueOf(-s9cVar.a)));
            p9cVar.setForumIcon(ms4.d(js4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            p9cVar.setTitleOverride(fi6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            p9cVar.setCustomMessage(fi6.M0(i4, null));
        }
        z = ((e) s9cVar).inPreviewMode;
        p9cVar.k0 = z;
        p9cVar.setArchivedPullAnimation(s9cVar.x);
        return new bh9(p9cVar);
    }
}
