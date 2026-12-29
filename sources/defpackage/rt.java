package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rt extends bh9 {
    public final Context c;
    public final st d;

    public rt(st stVar, Context context) {
        this.d = stVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.K;
    }

    @Override
    public final int d(int i) {
        st stVar = this.d;
        if (i < stVar.y || i >= stVar.H) {
            if (i == stVar.I) {
                return 1;
            }
            if (i != stVar.J && i != stVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = ci9Var.a;
        st stVar = this.d;
        ArrayList arrayList = stVar.h;
        if (d(i) == 0) {
            int i4 = i - stVar.y;
            pt ptVar = (pt) view;
            juc jucVar = (juc) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ptVar.b(jucVar, z);
            d69 d69Var = ptVar.f;
            i3 = ((e) stVar).currentAccount;
            boolean E0 = zz6.e0(i3).E0(jucVar.set.id, true);
            ptVar.a(E0, false, false);
            sp6 sp6Var = stVar.a;
            if (E0) {
                sp6Var.l(jucVar.set.id);
                if (d69Var != null) {
                    d69Var.a(false, false);
                }
            } else {
                if (sp6Var.h(jucVar.set.id) < 0) {
                    z2 = false;
                }
                if (d69Var != null) {
                    d69Var.a(z2, false);
                }
            }
            ptVar.setOnCheckedChangeListener(new n(this, jucVar, (byte) 13));
        } else if (d(i) == 2) {
            fje fjeVar = (fje) view;
            if (i == stVar.x) {
                fjeVar.setTopPadding(17);
                fjeVar.setBottomPadding(10);
                if (stVar.L == 5) {
                    i2 = 2131754088;
                } else {
                    i2 = 2131754077;
                }
                fjeVar.setText(fj6.M0(i2, null));
                return;
            }
            fjeVar.setTopPadding(10);
            fjeVar.setBottomPadding(17);
            fjeVar.setText(null);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new fje(context);
                }
            } else {
                view = new th6(context);
            }
        } else {
            pt ptVar = new pt(context, true);
            ane.h(yle.X5, null, ptVar);
            view = ptVar;
        }
        view.setLayoutParams(new oh9(-1, -2));
        return new ci9(view);
    }
}
