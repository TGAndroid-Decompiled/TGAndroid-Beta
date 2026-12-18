package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class dic extends oa {
    public final lic d;

    public dic(lic licVar) {
        this.d = licVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        return ((eic) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.co9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dic.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        lic licVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                cic cicVar = new cic(this, licVar.getParentActivity());
                licVar.I0 = cicVar;
                return new co9(cicVar);
            }
            js4 js4Var = new js4(viewGroup.getContext(), null);
            js4Var.setViewType(24);
            js4Var.setIsSingleCell(true);
            js4Var.x = true;
            return new co9(js4Var);
        }
        iic iicVar = new iic(licVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) licVar).currentAccount;
            boolean x = muc.x(ep7.s1(i2).X1(Long.valueOf(-licVar.a)));
            iicVar.setForumIcon(lw4.d(iw4.k[0], ""));
            if (!x) {
                i3 = 2131753053;
            } else {
                i3 = 2131753055;
            }
            iicVar.setTitleOverride(on6.M0(i3, null));
            if (!x) {
                i4 = 2131753054;
            } else {
                i4 = 2131753056;
            }
            iicVar.setCustomMessage(on6.M0(i4, null));
        }
        z = ((e) licVar).inPreviewMode;
        iicVar.n0 = z;
        iicVar.setArchivedPullAnimation(licVar.x);
        return new co9(iicVar);
    }
}
