package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class era extends bh9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final nsa r;

    public era(nsa nsaVar, Context context) {
        this.r = nsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (!this.e) {
            ?? tLMethod = new TLMethod();
            sbc s1 = eVar.getMessagesController().s1(F());
            tLMethod.user_id = s1;
            if (s1 instanceof ubc) {
                return;
            }
            tLMethod.limit = 100;
            tLMethod.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tLMethod, new dra(this, (byte) 0));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        nsa nsaVar = this.r;
        long j = nsaVar.c1;
        if (gj3.B(j)) {
            return nsaVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        k2d b2;
        if (!this.d.isEmpty() && (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) != null && !b2.bot && !b2.self && !faf.z(b2)) {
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
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof l59) {
                l59 l59Var = (l59) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                l59Var.w((bxb) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                l59Var.P = z;
            }
        } else if (i2 == 25 && (view instanceof br6)) {
            ((br6) view).b(2131232191, 5, fj6.a0(null, null, 2131751668, faf.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        l59 l59Var;
        nsa nsaVar = this.r;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    lp4 lp4Var = new lp4(context, uleVar);
                    lp4Var.setIsSingleCell(true);
                    lp4Var.x = false;
                    lp4Var.setViewType(1);
                    l59Var = lp4Var;
                } else {
                    br6 br6Var = new br6(context, uleVar);
                    br6Var.a(yle.p6, yle.o6);
                    br6Var.setTextLeft(nm.C);
                    l59Var = br6Var;
                }
            } else {
                nj G = nsa.G(6, nsaVar.c1, uleVar, context);
                G.setLayoutParams(new oh9(-1, -1));
                return new ci9(G);
            }
        } else {
            l59 l59Var2 = new l59(context, uleVar);
            l59Var2.I0 = true;
            l59Var = l59Var2;
        }
        return zt6.i(l59Var, l59Var, -1, -2);
    }
}
