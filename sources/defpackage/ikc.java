package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class ikc extends oa {
    public final qkc d;

    public ikc(qkc qkcVar) {
        this.d = qkcVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        return ((jkc) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.vp9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikc.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        qkc qkcVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                hkc hkcVar = new hkc(this, qkcVar.getParentActivity());
                qkcVar.I0 = hkcVar;
                return new vp9(hkcVar);
            }
            pt4 pt4Var = new pt4(viewGroup.getContext(), null);
            pt4Var.setViewType(24);
            pt4Var.setIsSingleCell(true);
            pt4Var.x = true;
            return new vp9(pt4Var);
        }
        nkc nkcVar = new nkc(qkcVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) qkcVar).currentAccount;
            boolean x = uwc.x(pq7.v1(i2).a2(Long.valueOf(-qkcVar.a)));
            nkcVar.setForumIcon(px4.d(mx4.k[0], ""));
            if (!x) {
                i3 = 2131753021;
            } else {
                i3 = 2131753023;
            }
            nkcVar.setTitleOverride(xo6.M0(i3, null));
            if (!x) {
                i4 = 2131753022;
            } else {
                i4 = 2131753024;
            }
            nkcVar.setCustomMessage(xo6.M0(i4, null));
        }
        z = ((e) qkcVar).inPreviewMode;
        nkcVar.n0 = z;
        nkcVar.setArchivedPullAnimation(qkcVar.x);
        return new vp9(nkcVar);
    }
}
