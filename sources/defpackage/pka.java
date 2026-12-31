package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class pka extends qb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final tla r;

    public pka(tla tlaVar, Context context) {
        this.r = tlaVar;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (!this.e) {
            ?? tLMethod = new TLMethod();
            w7c s1 = eVar.getMessagesController().s1(F());
            tLMethod.user_id = s1;
            if (s1 instanceof y7c) {
                return;
            }
            tLMethod.limit = 100;
            tLMethod.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tLMethod, new oka(this, (byte) 0));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        tla tlaVar = this.r;
        long j = tlaVar.c1;
        if (nth.B(j)) {
            return tlaVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        s8d b2;
        if (!this.d.isEmpty() && (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) != null && !b2.bot && !b2.self && !iif.z(b2)) {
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
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof f09) {
                f09 f09Var = (f09) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                f09Var.v((iqb) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                f09Var.P = z;
            }
        } else if (i2 == 25 && (view instanceof kn6)) {
            ((kn6) view).b(2131232191, 5, rf6.a0(null, null, 2131751668, iif.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        f09 f09Var;
        tla tlaVar = this.r;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    zm4 zm4Var = new zm4(context, wueVar);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.x = false;
                    zm4Var.setViewType(1);
                    f09Var = zm4Var;
                } else {
                    kn6 kn6Var = new kn6(context, wueVar);
                    kn6Var.a(ave.p6, ave.o6);
                    kn6Var.setTextLeft(pm.C);
                    f09Var = kn6Var;
                }
            } else {
                pj G = tla.G(6, tlaVar.c1, wueVar, context);
                G.setLayoutParams(new dc9(-1, -1));
                return new rc9(G);
            }
        } else {
            f09 f09Var2 = new f09(context, wueVar);
            f09Var2.I0 = true;
            f09Var = f09Var2;
        }
        return zo6.j(f09Var, f09Var, -1, -2);
    }
}
