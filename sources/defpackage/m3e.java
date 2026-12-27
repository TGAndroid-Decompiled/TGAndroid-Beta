package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class m3e extends oa {
    public final u3e d;

    public m3e(u3e u3eVar) {
        this.d = u3eVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        return ((n3e) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.pp9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3e.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        u3e u3eVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                l3e l3eVar = new l3e(this, u3eVar.getParentActivity());
                u3eVar.I0 = l3eVar;
                return new pp9(l3eVar);
            }
            it4 it4Var = new it4(viewGroup.getContext(), null);
            it4Var.setViewType(24);
            it4Var.setIsSingleCell(true);
            it4Var.x = true;
            return new pp9(it4Var);
        }
        r3e r3eVar = new r3e(u3eVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) u3eVar).currentAccount;
            boolean x = zfe.x(kq7.w1(i2).b2(Long.valueOf(-u3eVar.a)));
            r3eVar.setForumIcon(jx4.d(gx4.k[0], ""));
            if (!x) {
                i3 = 2131753021;
            } else {
                i3 = 2131753023;
            }
            r3eVar.setTitleOverride(qo6.M0(i3, null));
            if (!x) {
                i4 = 2131753022;
            } else {
                i4 = 2131753024;
            }
            r3eVar.setCustomMessage(qo6.M0(i4, null));
        }
        z = ((e) u3eVar).inPreviewMode;
        r3eVar.n0 = z;
        r3eVar.setArchivedPullAnimation(u3eVar.x);
        return new pp9(r3eVar);
    }
}
