package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class apa extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final oqa f;

    public apa(oqa oqaVar, Context context) {
        this.f = oqaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(boolean z) {
        oqa oqaVar = this.f;
        long j = oqaVar.m1;
        e eVar = oqaVar.y1;
        if (eVar != null) {
            if (ai3.y(j)) {
                TLRPC.Chat M0 = qh7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !se2.V(M0)) {
                    return;
                }
            } else if (qh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            sg7 L0 = qh7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && se2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !uic.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(ef9 ef9Var, int i) {
        c29 c29Var;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 17) {
            if (view instanceof c29) {
                c29Var = (c29) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof lpa) {
                c29Var = ((lpa) view).b;
            } else {
                return;
            }
        } else {
            c29Var = null;
        }
        c29 c29Var2 = c29Var;
        if (c29Var2 != null) {
            ArrayList arrayList = this.d;
            c29Var2.z(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            c29Var2.M = z;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        oqa oqaVar = this.f;
        if (i == 18) {
            e eVar = oqaVar.y1;
            if (eVar == null) {
                currentAccount = uic.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (oqaVar.m1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new lpa(i2, this.c, z2, oqaVar.I1, new kna(this, (byte) 2));
        } else {
            c29 c29Var = new c29(this.c, oqaVar.I1);
            c29Var.F0 = true;
            view = c29Var;
        }
        view.setLayoutParams(new qe9(-1, -2));
        return new ef9(view);
    }
}
