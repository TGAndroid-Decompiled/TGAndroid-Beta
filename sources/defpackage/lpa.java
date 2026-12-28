package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class lpa extends jf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final uqa r;

    public lpa(uqa uqaVar, Context context) {
        this.r = uqaVar;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (!this.e) {
            ?? tLMethod = new TLMethod();
            b9c s1 = eVar.getMessagesController().s1(F());
            tLMethod.user_id = s1;
            if (s1 instanceof d9c) {
                return;
            }
            tLMethod.limit = 100;
            tLMethod.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tLMethod, new kpa(this, (byte) 0));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        uqa uqaVar = this.r;
        long j = uqaVar.c1;
        if (fj3.B(j)) {
            return uqaVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        qzc b2;
        if (!this.d.isEmpty() && (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) != null && !b2.bot && !b2.self && !n6f.z(b2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty()) {
            if (G()) {
                size++;
            }
            if (!this.h) {
                return size + 1;
            }
            return size;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        if (i < arrayList.size()) {
            return 14;
        }
        return 16;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof t39) {
                t39 t39Var = (t39) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                t39Var.w((tub) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                t39Var.P = z;
            }
        } else if (i2 == 25 && (view instanceof gq6)) {
            ((gq6) view).b(2131232191, 5, ki6.a0(null, null, 2131751668, n6f.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        t39 t39Var;
        uqa uqaVar = this.r;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    kp4 kp4Var = new kp4(context, wieVar);
                    kp4Var.setIsSingleCell(true);
                    kp4Var.x = false;
                    kp4Var.setViewType(1);
                    t39Var = kp4Var;
                } else {
                    gq6 gq6Var = new gq6(context, wieVar);
                    gq6Var.a(aje.p6, aje.o6);
                    gq6Var.setTextLeft(nm.C);
                    t39Var = gq6Var;
                }
            } else {
                nj G = uqa.G(6, uqaVar.c1, wieVar, context);
                G.setLayoutParams(new wf9(-1, -1));
                return new kg9(G);
            }
        } else {
            t39 t39Var2 = new t39(context, wieVar);
            t39Var2.I0 = true;
            t39Var = t39Var2;
        }
        return ss6.i(t39Var, t39Var, -1, -2);
    }
}
