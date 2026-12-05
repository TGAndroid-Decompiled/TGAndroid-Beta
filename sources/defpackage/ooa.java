package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ooa extends sd9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final bqa f;

    public ooa(bqa bqaVar, Context context) {
        this.f = bqaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final void E(boolean z) {
        bqa bqaVar = this.f;
        long j = bqaVar.m1;
        e eVar = bqaVar.y1;
        if (eVar != null) {
            if (uh3.y(j)) {
                TLRPC.Chat M0 = kh7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ne2.V(M0)) {
                    return;
                }
            } else if (kh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            mg7 L0 = kh7.s1(eVar.getCurrentAccount()).L0(j);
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
            if (!arrayList.isEmpty() && !nic.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(ue9 ue9Var, int i) {
        t19 t19Var;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 17) {
            if (view instanceof t19) {
                t19Var = (t19) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof zoa) {
                t19Var = ((zoa) view).b;
            } else {
                return;
            }
        } else {
            t19Var = null;
        }
        t19 t19Var2 = t19Var;
        if (t19Var2 != null) {
            ArrayList arrayList = this.d;
            t19Var2.x(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            t19Var2.N = z;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View t19Var;
        int currentAccount;
        boolean z;
        bqa bqaVar = this.f;
        if (i == 18) {
            e eVar = bqaVar.y1;
            if (eVar == null) {
                currentAccount = nic.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (bqaVar.m1 > 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            t19Var = new zoa(i2, this.c, z2, bqaVar.I1, new yma(this, (byte) 2));
        } else {
            t19Var = new t19(this.c, bqaVar.I1);
        }
        t19Var.setLayoutParams(new ge9(-1, -2));
        return new ue9(t19Var);
    }
}
