package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f0b extends no9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final s1b f;

    public f0b(s1b s1bVar, Context context) {
        this.f = s1bVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(boolean z) {
        s1b s1bVar = this.f;
        long j = s1bVar.c1;
        e eVar = s1bVar.k1;
        if (eVar != null) {
            if (dm3.y(j)) {
                TLRPC.Chat O0 = kq7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !yg2.V(O0)) {
                    return;
                }
            } else if (kq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            lp7 N0 = kq7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && yg2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !mfe.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(pp9 pp9Var, int i) {
        pc9 pc9Var;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 17) {
            if (view instanceof pc9) {
                pc9Var = (pc9) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof q0b) {
                pc9Var = ((q0b) view).b;
            } else {
                return;
            }
        } else {
            pc9Var = null;
        }
        pc9 pc9Var2 = pc9Var;
        if (pc9Var2 != null) {
            ArrayList arrayList = this.d;
            pc9Var2.t(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            pc9Var2.P = z;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        s1b s1bVar = this.f;
        if (i == 18) {
            e eVar = s1bVar.k1;
            if (eVar == null) {
                currentAccount = mfe.w0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (s1bVar.c1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new q0b(i2, this.c, z2, s1bVar.u1, new yja(this, (byte) 18));
        } else {
            pc9 pc9Var = new pc9(this.c, s1bVar.u1);
            pc9Var.I0 = true;
            view = pc9Var;
        }
        view.setLayoutParams(new bp9(-1, -2));
        return new pp9(view);
    }
}
