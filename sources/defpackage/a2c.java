package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class a2c extends ka {
    public final k2c d;

    public a2c(k2c k2cVar) {
        this.d = k2cVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        return ((b2c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.na9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2c.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        k2c k2cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                z1c z1cVar = new z1c(this, k2cVar.getParentActivity());
                k2cVar.F0 = z1cVar;
                return new na9(z1cVar);
            }
            pl4 pl4Var = new pl4(viewGroup.getContext(), null);
            pl4Var.setViewType(24);
            pl4Var.setIsSingleCell(true);
            pl4Var.x = true;
            return new na9(pl4Var);
        }
        g2c g2cVar = new g2c(k2cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) k2cVar).currentAccount;
            boolean x = cec.x(ce7.s1(i2).X1(Long.valueOf(-k2cVar.a)));
            g2cVar.setForumIcon(pp4.e(mp4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            g2cVar.setTitleOverride(sc6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            g2cVar.setCustomMessage(sc6.M0(i4, null));
        }
        z = ((e) k2cVar).inPreviewMode;
        g2cVar.l0 = z;
        g2cVar.setArchivedPullAnimation(k2cVar.x);
        return new na9(g2cVar);
    }
}
