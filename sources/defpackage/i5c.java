package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class i5c extends la {
    public final r5c d;

    public i5c(r5c r5cVar) {
        this.d = r5cVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        return ((j5c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.pd9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5c.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        r5c r5cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                h5c h5cVar = new h5c(this, r5cVar.getParentActivity());
                r5cVar.F0 = h5cVar;
                return new pd9(h5cVar);
            }
            mn4 mn4Var = new mn4(viewGroup.getContext(), null);
            mn4Var.setViewType(24);
            mn4Var.setIsSingleCell(true);
            mn4Var.x = true;
            return new pd9(mn4Var);
        }
        o5c o5cVar = new o5c(r5cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) r5cVar).currentAccount;
            boolean x = mhc.x(ah7.s1(i2).X1(Long.valueOf(-r5cVar.a)));
            o5cVar.setForumIcon(lr4.e(ir4.k[0], ""));
            if (!x) {
                i3 = 2131753051;
            } else {
                i3 = 2131753053;
            }
            o5cVar.setTitleOverride(qf6.M0(i3, null));
            if (!x) {
                i4 = 2131753052;
            } else {
                i4 = 2131753054;
            }
            o5cVar.setCustomMessage(qf6.M0(i4, null));
        }
        z = ((e) r5cVar).inPreviewMode;
        o5cVar.l0 = z;
        o5cVar.setArchivedPullAnimation(r5cVar.x);
        return new pd9(o5cVar);
    }
}
