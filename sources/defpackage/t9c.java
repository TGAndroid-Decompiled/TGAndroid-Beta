package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class t9c extends oa {
    public final bac d;

    public t9c(bac bacVar) {
        this.d = bacVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        return ((u9c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.fh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9c.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        bac bacVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                s9c s9cVar = new s9c(this, bacVar.getParentActivity());
                bacVar.F0 = s9cVar;
                return new fh9(s9cVar);
            }
            ro4 ro4Var = new ro4(viewGroup.getContext(), null);
            ro4Var.setViewType(24);
            ro4Var.setIsSingleCell(true);
            ro4Var.x = true;
            return new fh9(ro4Var);
        }
        y9c y9cVar = new y9c(bacVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) bacVar).currentAccount;
            boolean x = tlc.x(mj7.s1(i2).X1(Long.valueOf(-bacVar.a)));
            y9cVar.setForumIcon(ps4.d(ms4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            y9cVar.setTitleOverride(ii6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            y9cVar.setCustomMessage(ii6.M0(i4, null));
        }
        z = ((e) bacVar).inPreviewMode;
        y9cVar.k0 = z;
        y9cVar.setArchivedPullAnimation(bacVar.x);
        return new fh9(y9cVar);
    }
}
