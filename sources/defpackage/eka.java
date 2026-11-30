package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eka extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final sla f;

    public eka(sla slaVar, Context context) {
        this.f = slaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(boolean z) {
        sla slaVar = this.f;
        long j = slaVar.m1;
        e eVar = slaVar.y1;
        if (eVar != null) {
            if (fg3.y(j)) {
                TLRPC.Chat M0 = ce7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !fd2.V(M0)) {
                    return;
                }
            } else if (ce7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ed7 L0 = ce7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && fd2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !pdc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(na9 na9Var, int i) {
        hx8 hx8Var;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 17) {
            if (view instanceof hx8) {
                hx8Var = (hx8) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof qka) {
                hx8Var = ((qka) view).b;
            } else {
                return;
            }
        } else {
            hx8Var = null;
        }
        hx8 hx8Var2 = hx8Var;
        if (hx8Var2 != null) {
            ArrayList arrayList = this.d;
            hx8Var2.C(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            hx8Var2.N = z;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View hx8Var;
        int currentAccount;
        boolean z;
        sla slaVar = this.f;
        if (i == 18) {
            e eVar = slaVar.y1;
            if (eVar == null) {
                currentAccount = pdc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (slaVar.m1 > 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            hx8Var = new qka(i2, this.c, z2, slaVar.I1, new jz9(this, (byte) 24));
        } else {
            hx8Var = new hx8(this.c, slaVar.I1);
        }
        hx8Var.setLayoutParams(new z99(-1, -2));
        return new na9(hx8Var);
    }
}
