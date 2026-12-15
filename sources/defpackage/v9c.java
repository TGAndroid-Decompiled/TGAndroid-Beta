package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class v9c extends oa {
    public final dac d;

    public v9c(dac dacVar) {
        this.d = dacVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        return ((w9c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.hh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9c.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        dac dacVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                u9c u9cVar = new u9c(this, dacVar.getParentActivity());
                dacVar.F0 = u9cVar;
                return new hh9(u9cVar);
            }
            ro4 ro4Var = new ro4(viewGroup.getContext(), null);
            ro4Var.setViewType(24);
            ro4Var.setIsSingleCell(true);
            ro4Var.x = true;
            return new hh9(ro4Var);
        }
        aac aacVar = new aac(dacVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) dacVar).currentAccount;
            boolean x = wlc.x(oj7.s1(i2).X1(Long.valueOf(-dacVar.a)));
            aacVar.setForumIcon(ps4.d(ms4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            aacVar.setTitleOverride(ki6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            aacVar.setCustomMessage(ki6.M0(i4, null));
        }
        z = ((e) dacVar).inPreviewMode;
        aacVar.k0 = z;
        aacVar.setArchivedPullAnimation(dacVar.x);
        return new hh9(aacVar);
    }
}
