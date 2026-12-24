package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n0b extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final a2b f;

    public n0b(a2b a2bVar, Context context) {
        this.f = a2bVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E(boolean z) {
        a2b a2bVar = this.f;
        long j = a2bVar.c1;
        e eVar = a2bVar.k1;
        if (eVar != null) {
            if (km3.y(j)) {
                TLRPC.Chat N0 = pq7.v1(eVar.getCurrentAccount()).N0(Long.valueOf(-j));
                if (N0 == null || !hh2.V(N0)) {
                    return;
                }
            } else if (pq7.v1(eVar.getCurrentAccount()).a2(Long.valueOf(j)) == null) {
                return;
            }
            qp7 M0 = pq7.v1(eVar.getCurrentAccount()).M0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (M0 != null) {
                ArrayList arrayList2 = M0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && hh2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !hwc.h(eVar.getCurrentAccount()).p()) {
                i = M0.c;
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
    public final void t(vp9 vp9Var, int i) {
        tc9 tc9Var;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 17) {
            if (view instanceof tc9) {
                tc9Var = (tc9) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof y0b) {
                tc9Var = ((y0b) view).b;
            } else {
                return;
            }
        } else {
            tc9Var = null;
        }
        tc9 tc9Var2 = tc9Var;
        if (tc9Var2 != null) {
            ArrayList arrayList = this.d;
            tc9Var2.v(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            tc9Var2.P = z;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        a2b a2bVar = this.f;
        if (i == 18) {
            e eVar = a2bVar.k1;
            if (eVar == null) {
                currentAccount = hwc.w0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (a2bVar.c1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new y0b(i2, this.c, z2, a2bVar.u1, new fka(this, (byte) 18));
        } else {
            tc9 tc9Var = new tc9(this.c, a2bVar.u1);
            tc9Var.I0 = true;
            view = tc9Var;
        }
        view.setLayoutParams(new hp9(-1, -2));
        return new vp9(view);
    }
}
