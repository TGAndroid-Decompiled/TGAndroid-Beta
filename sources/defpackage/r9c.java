package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class r9c extends oa {
    public final z9c d;

    public r9c(z9c z9cVar) {
        this.d = z9cVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        return ((s9c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.eh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9c.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        z9c z9cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                q9c q9cVar = new q9c(this, z9cVar.getParentActivity());
                z9cVar.F0 = q9cVar;
                return new eh9(q9cVar);
            }
            qo4 qo4Var = new qo4(viewGroup.getContext(), null);
            qo4Var.setViewType(24);
            qo4Var.setIsSingleCell(true);
            qo4Var.x = true;
            return new eh9(qo4Var);
        }
        w9c w9cVar = new w9c(z9cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) z9cVar).currentAccount;
            boolean x = rlc.x(lj7.s1(i2).X1(Long.valueOf(-z9cVar.a)));
            w9cVar.setForumIcon(os4.d(ls4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            w9cVar.setTitleOverride(hi6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            w9cVar.setCustomMessage(hi6.M0(i4, null));
        }
        z = ((e) z9cVar).inPreviewMode;
        w9cVar.k0 = z;
        w9cVar.setArchivedPullAnimation(z9cVar.x);
        return new eh9(w9cVar);
    }
}
