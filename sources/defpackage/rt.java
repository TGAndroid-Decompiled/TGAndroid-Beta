package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rt extends jf9 {
    public final Context c;
    public final st d;

    public rt(st stVar, Context context) {
        this.d = stVar;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 0) {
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
    public final void t(kg9 kg9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = kg9Var.a;
        st stVar = this.d;
        ArrayList arrayList = stVar.h;
        if (d(i) == 0) {
            int i4 = i - stVar.y;
            pt ptVar = (pt) view;
            rrc rrcVar = (rrc) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ptVar.b(rrcVar, z);
            l49 l49Var = ptVar.f;
            i3 = ((e) stVar).currentAccount;
            boolean E0 = sy6.e0(i3).E0(rrcVar.set.id, true);
            ptVar.a(E0, false, false);
            xo6 xo6Var = stVar.a;
            if (E0) {
                xo6Var.l(rrcVar.set.id);
                if (l49Var != null) {
                    l49Var.a(false, false);
                }
            } else {
                if (xo6Var.h(rrcVar.set.id) < 0) {
                    z2 = false;
                }
                if (l49Var != null) {
                    l49Var.a(z2, false);
                }
            }
            ptVar.setOnCheckedChangeListener(new n(this, rrcVar, (byte) 13));
        } else if (d(i) == 2) {
            jge jgeVar = (jge) view;
            if (i == stVar.x) {
                jgeVar.setTopPadding(17);
                jgeVar.setBottomPadding(10);
                if (stVar.L == 5) {
                    i2 = 2131754088;
                } else {
                    i2 = 2131754077;
                }
                jgeVar.setText(ki6.M0(i2, null));
                return;
            }
            jgeVar.setTopPadding(10);
            jgeVar.setBottomPadding(17);
            jgeVar.setText(null);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new jge(context);
                }
            } else {
                view = new ph6(context);
            }
        } else {
            pt ptVar = new pt(context, true);
            cke.h(aje.X5, null, ptVar);
            view = ptVar;
        }
        view.setLayoutParams(new wf9(-1, -2));
        return new kg9(view);
    }
}
