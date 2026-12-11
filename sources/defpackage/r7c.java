package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class r7c extends na {
    public final z7c d;

    public r7c(z7c z7cVar) {
        this.d = z7cVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        return ((s7c) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.zf9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7c.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        z7c z7cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                q7c q7cVar = new q7c(this, z7cVar.getParentActivity());
                z7cVar.F0 = q7cVar;
                return new zf9(q7cVar);
            }
            ao4 ao4Var = new ao4(viewGroup.getContext(), null);
            ao4Var.setViewType(24);
            ao4Var.setIsSingleCell(true);
            ao4Var.x = true;
            return new zf9(ao4Var);
        }
        w7c w7cVar = new w7c(z7cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) z7cVar).currentAccount;
            boolean x = rjc.x(li7.s1(i2).X1(Long.valueOf(-z7cVar.a)));
            w7cVar.setForumIcon(zr4.e(wr4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            w7cVar.setTitleOverride(jh6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            w7cVar.setCustomMessage(jh6.M0(i4, null));
        }
        z = ((e) z7cVar).inPreviewMode;
        w7cVar.k0 = z;
        w7cVar.setArchivedPullAnimation(z7cVar.x);
        return new zf9(w7cVar);
    }
}
