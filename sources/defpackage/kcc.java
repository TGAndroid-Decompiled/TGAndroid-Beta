package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class kcc extends oa {
    public final scc d;

    public kcc(scc sccVar) {
        this.d = sccVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        return ((lcc) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.cj9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kcc.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        scc sccVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                jcc jccVar = new jcc(this, sccVar.getParentActivity());
                sccVar.F0 = jccVar;
                return new cj9(jccVar);
            }
            po4 po4Var = new po4(viewGroup.getContext(), null);
            po4Var.setViewType(24);
            po4Var.setIsSingleCell(true);
            po4Var.x = true;
            return new cj9(po4Var);
        }
        pcc pccVar = new pcc(sccVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) sccVar).currentAccount;
            boolean x = moc.x(pk7.u1(i2).Z1(Long.valueOf(-sccVar.a)));
            pccVar.setForumIcon(ps4.d(ms4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            pccVar.setTitleOverride(wi6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            pccVar.setCustomMessage(wi6.M0(i4, null));
        }
        z = ((e) sccVar).inPreviewMode;
        pccVar.k0 = z;
        pccVar.setArchivedPullAnimation(sccVar.x);
        return new cj9(pccVar);
    }
}
