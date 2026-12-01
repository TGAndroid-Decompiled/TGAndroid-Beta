package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qma extends tb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final foa f;

    public qma(foa foaVar, Context context) {
        this.f = foaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E(boolean z) {
        foa foaVar = this.f;
        long j = foaVar.m1;
        e eVar = foaVar.y1;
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
            if (!arrayList.isEmpty() && !dgc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(zc9 zc9Var, int i) {
        uz8 uz8Var;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 17) {
            if (view instanceof uz8) {
                uz8Var = (uz8) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof cna) {
                uz8Var = ((cna) view).b;
            } else {
                return;
            }
        } else {
            uz8Var = null;
        }
        uz8 uz8Var2 = uz8Var;
        if (uz8Var2 != null) {
            ArrayList arrayList = this.d;
            uz8Var2.y(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            uz8Var2.N = z;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View uz8Var;
        int currentAccount;
        boolean z;
        foa foaVar = this.f;
        if (i == 18) {
            e eVar = foaVar.y1;
            if (eVar == null) {
                currentAccount = dgc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (foaVar.m1 > 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            uz8Var = new cna(i2, this.c, z2, foaVar.I1, new n0a(this, (byte) 28));
        } else {
            uz8Var = new uz8(this.c, foaVar.I1);
        }
        uz8Var.setLayoutParams(new lc9(-1, -2));
        return new zc9(uz8Var);
    }
}
