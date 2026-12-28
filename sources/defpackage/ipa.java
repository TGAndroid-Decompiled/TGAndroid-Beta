package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ipa extends jf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final uqa f;

    public ipa(uqa uqaVar, Context context) {
        this.f = uqaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(boolean z) {
        uqa uqaVar = this.f;
        long j = uqaVar.c1;
        e eVar = uqaVar.k1;
        if (eVar != null) {
            if (fj3.y(j)) {
                tub O0 = gj7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !pe2.V(O0)) {
                    return;
                }
            } else if (gj7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            ii7 N0 = gj7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof tub) && pe2.r0((tub) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !b6f.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(kg9 kg9Var, int i) {
        t39 t39Var;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 17) {
            if (view instanceof t39) {
                t39Var = (t39) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof upa) {
                t39Var = ((upa) view).b;
            } else {
                return;
            }
        } else {
            t39Var = null;
        }
        t39 t39Var2 = t39Var;
        if (t39Var2 != null) {
            ArrayList arrayList = this.d;
            t39Var2.w(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            t39Var2.P = z;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        uqa uqaVar = this.f;
        if (i == 18) {
            e eVar = uqaVar.k1;
            if (eVar == null) {
                currentAccount = b6f.w0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (uqaVar.c1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new upa(i2, this.c, z2, uqaVar.u1, new i7a(this, (byte) 21));
        } else {
            t39 t39Var = new t39(this.c, uqaVar.u1);
            t39Var.I0 = true;
            view = t39Var;
        }
        view.setLayoutParams(new wf9(-1, -2));
        return new kg9(view);
    }
}
