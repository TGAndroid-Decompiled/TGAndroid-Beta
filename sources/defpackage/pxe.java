package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class pxe extends ma {
    public final xxe d;

    public pxe(xxe xxeVar) {
        this.d = xxeVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
        return ((qxe) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.ci9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pxe.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        xxe xxeVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                oxe oxeVar = new oxe(this, xxeVar.getParentActivity());
                xxeVar.I0 = oxeVar;
                return new ci9(oxeVar);
            }
            lp4 lp4Var = new lp4(viewGroup.getContext(), null);
            lp4Var.setViewType(24);
            lp4Var.setIsSingleCell(true);
            lp4Var.x = true;
            return new ci9(lp4Var);
        }
        uxe uxeVar = new uxe(xxeVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) xxeVar).currentAccount;
            boolean x = faf.x(mk7.w1(i2).b2(Long.valueOf(-xxeVar.a)));
            uxeVar.setForumIcon(lt4.d(it4.k[0], ""));
            if (!x) {
                i3 = 2131753021;
            } else {
                i3 = 2131753023;
            }
            uxeVar.setTitleOverride(fj6.M0(i3, null));
            if (!x) {
                i4 = 2131753022;
            } else {
                i4 = 2131753024;
            }
            uxeVar.setCustomMessage(fj6.M0(i4, null));
        }
        z = ((e) xxeVar).inPreviewMode;
        uxeVar.n0 = z;
        uxeVar.setArchivedPullAnimation(xxeVar.x);
        return new ci9(uxeVar);
    }
}
