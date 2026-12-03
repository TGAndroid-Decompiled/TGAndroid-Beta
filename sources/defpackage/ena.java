package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ena extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final toa f;

    public ena(toa toaVar, Context context) {
        this.f = toaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(boolean z) {
        toa toaVar = this.f;
        long j = toaVar.m1;
        e eVar = toaVar.y1;
        if (eVar != null) {
            if (uh3.y(j)) {
                TLRPC.Chat M0 = yg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ne2.V(M0)) {
                    return;
                }
            } else if (yg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ag7 L0 = yg7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && ne2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !xgc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(od9 od9Var, int i) {
        k09 k09Var;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 17) {
            if (view instanceof k09) {
                k09Var = (k09) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof qna) {
                k09Var = ((qna) view).b;
            } else {
                return;
            }
        } else {
            k09Var = null;
        }
        k09 k09Var2 = k09Var;
        if (k09Var2 != null) {
            ArrayList arrayList = this.d;
            k09Var2.y(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            k09Var2.N = z;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View k09Var;
        int currentAccount;
        boolean z;
        toa toaVar = this.f;
        if (i == 18) {
            e eVar = toaVar.y1;
            if (eVar == null) {
                currentAccount = xgc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (toaVar.m1 > 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            k09Var = new qna(i2, this.c, z2, toaVar.I1, new e1a(this, (byte) 27));
        } else {
            k09Var = new k09(this.c, toaVar.I1);
        }
        k09Var.setLayoutParams(new ad9(-1, -2));
        return new od9(k09Var);
    }
}
