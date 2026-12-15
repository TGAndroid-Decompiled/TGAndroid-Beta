package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bra extends cg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final qsa f;

    public bra(qsa qsaVar, Context context) {
        this.f = qsaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final void E(boolean z) {
        qsa qsaVar = this.f;
        long j = qsaVar.m1;
        e eVar = qsaVar.y1;
        if (eVar != null) {
            if (si3.y(j)) {
                TLRPC.Chat M0 = lj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (lj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            li7 L0 = lj7.s1(eVar.getCurrentAccount()).L0(j);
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
            if (!arrayList.isEmpty() && !dlc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(eh9 eh9Var, int i) {
        g49 g49Var;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 17) {
            if (view instanceof g49) {
                g49Var = (g49) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof nra) {
                g49Var = ((nra) view).b;
            } else {
                return;
            }
        } else {
            g49Var = null;
        }
        g49 g49Var2 = g49Var;
        if (g49Var2 != null) {
            ArrayList arrayList = this.d;
            g49Var2.z(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            g49Var2.M = z;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        qsa qsaVar = this.f;
        if (i == 18) {
            e eVar = qsaVar.y1;
            if (eVar == null) {
                currentAccount = dlc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (qsaVar.m1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new nra(i2, this.c, z2, qsaVar.I1, new zea(this, (byte) 9));
        } else {
            g49 g49Var = new g49(this.c, qsaVar.I1);
            g49Var.F0 = true;
            view = g49Var;
        }
        view.setLayoutParams(new qg9(-1, -2));
        return new eh9(view);
    }
}
