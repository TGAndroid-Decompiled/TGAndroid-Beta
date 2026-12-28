package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class mue extends ma {
    public final uue d;

    public mue(uue uueVar) {
        this.d = uueVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        return ((nue) this.d.b.get(i)).a;
    }

    @Override
    public final void f() {
        this.d.c = b();
        super.f();
    }

    @Override
    public final void t(defpackage.kg9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mue.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        uue uueVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                lue lueVar = new lue(this, uueVar.getParentActivity());
                uueVar.I0 = lueVar;
                return new kg9(lueVar);
            }
            kp4 kp4Var = new kp4(viewGroup.getContext(), null);
            kp4Var.setViewType(24);
            kp4Var.setIsSingleCell(true);
            kp4Var.x = true;
            return new kg9(kp4Var);
        }
        rue rueVar = new rue(uueVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) uueVar).currentAccount;
            boolean x = n6f.x(gj7.w1(i2).b2(Long.valueOf(-uueVar.a)));
            rueVar.setForumIcon(kt4.d(ht4.k[0], ""));
            if (!x) {
                i3 = 2131753021;
            } else {
                i3 = 2131753023;
            }
            rueVar.setTitleOverride(ki6.M0(i3, null));
            if (!x) {
                i4 = 2131753022;
            } else {
                i4 = 2131753024;
            }
            rueVar.setCustomMessage(ki6.M0(i4, null));
        }
        z = ((e) uueVar).inPreviewMode;
        rueVar.n0 = z;
        rueVar.setArchivedPullAnimation(uueVar.x);
        return new kg9(rueVar);
    }
}
