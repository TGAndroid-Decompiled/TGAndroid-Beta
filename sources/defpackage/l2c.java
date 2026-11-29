package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class l2c extends la {
    public final u2c d;

    public l2c(u2c u2cVar) {
        this.d = u2cVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        return ((m2c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.xa9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l2c.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        u2c u2cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                k2c k2cVar = new k2c(this, u2cVar.getParentActivity());
                u2cVar.F0 = k2cVar;
                return new xa9(k2cVar);
            }
            xl4 xl4Var = new xl4(viewGroup.getContext(), null);
            xl4Var.setViewType(24);
            xl4Var.setIsSingleCell(true);
            xl4Var.x = true;
            return new xa9(xl4Var);
        }
        r2c r2cVar = new r2c(u2cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) u2cVar).currentAccount;
            boolean x = nec.x(ye7.t1(i2).Y1(Long.valueOf(-u2cVar.a)));
            r2cVar.setForumIcon(up4.e(rp4.k[0], ""));
            if (!x) {
                i3 = 2131753027;
            } else {
                i3 = 2131753029;
            }
            r2cVar.setTitleOverride(nd6.M0(i3, null));
            if (!x) {
                i4 = 2131753028;
            } else {
                i4 = 2131753030;
            }
            r2cVar.setCustomMessage(nd6.M0(i4, null));
        }
        z = ((e) u2cVar).inPreviewMode;
        r2cVar.l0 = z;
        r2cVar.setArchivedPullAnimation(u2cVar.x);
        return new xa9(r2cVar);
    }
}
