package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class era extends fg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final tsa f;

    public era(tsa tsaVar, Context context) {
        this.f = tsaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final void E(boolean z) {
        tsa tsaVar = this.f;
        long j = tsaVar.m1;
        e eVar = tsaVar.y1;
        if (eVar != null) {
            if (si3.y(j)) {
                TLRPC.Chat M0 = oj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (oj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            oi7 L0 = oj7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && bf2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !ilc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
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
    public final void t(hh9 hh9Var, int i) {
        k49 k49Var;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 17) {
            if (view instanceof k49) {
                k49Var = (k49) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof qra) {
                k49Var = ((qra) view).b;
            } else {
                return;
            }
        } else {
            k49Var = null;
        }
        k49 k49Var2 = k49Var;
        if (k49Var2 != null) {
            ArrayList arrayList = this.d;
            k49Var2.z(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            k49Var2.M = z;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        tsa tsaVar = this.f;
        if (i == 18) {
            e eVar = tsaVar.y1;
            if (eVar == null) {
                currentAccount = ilc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (tsaVar.m1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new qra(i2, this.c, z2, tsaVar.I1, new bfa(this, (byte) 10));
        } else {
            k49 k49Var = new k49(this.c, tsaVar.I1);
            k49Var.F0 = true;
            view = k49Var;
        }
        view.setLayoutParams(new tg9(-1, -2));
        return new hh9(view);
    }
}
