package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cra extends dg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final rsa f;

    public cra(rsa rsaVar, Context context) {
        this.f = rsaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    public final void E(boolean z) {
        rsa rsaVar = this.f;
        long j = rsaVar.m1;
        e eVar = rsaVar.y1;
        if (eVar != null) {
            if (si3.y(j)) {
                TLRPC.Chat M0 = mj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (mj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            mi7 L0 = mj7.s1(eVar.getCurrentAccount()).L0(j);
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
            if (!arrayList.isEmpty() && !glc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(fh9 fh9Var, int i) {
        h49 h49Var;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 17) {
            if (view instanceof h49) {
                h49Var = (h49) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof ora) {
                h49Var = ((ora) view).b;
            } else {
                return;
            }
        } else {
            h49Var = null;
        }
        h49 h49Var2 = h49Var;
        if (h49Var2 != null) {
            ArrayList arrayList = this.d;
            h49Var2.z(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            h49Var2.M = z;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        rsa rsaVar = this.f;
        if (i == 18) {
            e eVar = rsaVar.y1;
            if (eVar == null) {
                currentAccount = glc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (rsaVar.m1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new ora(i2, this.c, z2, rsaVar.I1, new afa(this, (byte) 9));
        } else {
            h49 h49Var = new h49(this.c, rsaVar.I1);
            h49Var.F0 = true;
            view = h49Var;
        }
        view.setLayoutParams(new rg9(-1, -2));
        return new fh9(view);
    }
}
