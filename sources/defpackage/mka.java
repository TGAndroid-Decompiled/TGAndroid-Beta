package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class mka extends qb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final tla f;

    public mka(tla tlaVar, Context context) {
        this.f = tlaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final void E(boolean z) {
        tla tlaVar = this.f;
        long j = tlaVar.c1;
        e eVar = tlaVar.k1;
        if (eVar != null) {
            if (nth.y(j)) {
                iqb O0 = gg7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !gd2.V(O0)) {
                    return;
                }
            } else if (gg7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            hf7 N0 = gg7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof iqb) && gd2.r0((iqb) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !zhf.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final int d(int i) {
        if (this.e > 0 && i == this.d.size() - 1) {
            return 18;
        }
        return 17;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        f09 f09Var;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 17) {
            if (view instanceof f09) {
                f09Var = (f09) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof yka) {
                f09Var = ((yka) view).b;
            } else {
                return;
            }
        } else {
            f09Var = null;
        }
        f09 f09Var2 = f09Var;
        if (f09Var2 != null) {
            ArrayList arrayList = this.d;
            f09Var2.v(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            f09Var2.P = z;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        tla tlaVar = this.f;
        if (i == 18) {
            e eVar = tlaVar.k1;
            if (eVar == null) {
                currentAccount = zhf.w0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (tlaVar.c1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new yka(i2, this.c, z2, tlaVar.u1, new d5a(this, (byte) 20));
        } else {
            f09 f09Var = new f09(this.c, tlaVar.u1);
            f09Var.I0 = true;
            view = f09Var;
        }
        view.setLayoutParams(new dc9(-1, -2));
        return new rc9(view);
    }
}
