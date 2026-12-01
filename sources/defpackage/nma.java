package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nma extends pb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final coa f;

    public nma(coa coaVar, Context context) {
        this.f = coaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    public final void E(boolean z) {
        coa coaVar = this.f;
        long j = coaVar.m1;
        e eVar = coaVar.y1;
        if (eVar != null) {
            if (bh3.y(j)) {
                TLRPC.Chat M0 = fg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ae2.V(M0)) {
                    return;
                }
            } else if (fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            hf7 L0 = fg7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && ae2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !yfc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(vc9 vc9Var, int i) {
        qz8 qz8Var;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        if (i2 == 17) {
            if (view instanceof qz8) {
                qz8Var = (qz8) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof zma) {
                qz8Var = ((zma) view).b;
            } else {
                return;
            }
        } else {
            qz8Var = null;
        }
        qz8 qz8Var2 = qz8Var;
        if (qz8Var2 != null) {
            ArrayList arrayList = this.d;
            qz8Var2.y(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            qz8Var2.N = z;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View qz8Var;
        int currentAccount;
        boolean z;
        coa coaVar = this.f;
        if (i == 18) {
            e eVar = coaVar.y1;
            if (eVar == null) {
                currentAccount = yfc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (coaVar.m1 > 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            qz8Var = new zma(i2, this.c, z2, coaVar.I1, new j0a(this, (byte) 28));
        } else {
            qz8Var = new qz8(this.c, coaVar.I1);
        }
        qz8Var.setLayoutParams(new hc9(-1, -2));
        return new vc9(qz8Var);
    }
}
