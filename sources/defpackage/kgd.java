package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class kgd implements wgd {
    public final ygd a;

    public kgd(ygd ygdVar) {
        this.a = ygdVar;
    }

    @Override
    public final void J0(int i) {
        ygd ygdVar = this.a;
        ygdVar.h();
        ygdVar.p.c(i);
    }

    @Override
    public final boolean c1() {
        ygd ygdVar = this.a;
        ygdVar.o.getClass();
        ygdVar.h();
        return true;
    }

    @Override
    public final th0 g(th0 th0Var) {
        ygd ygdVar = this.a;
        try {
            tgd tgdVar = ygdVar.o;
            r37 r37Var = tgdVar.N;
            ((Set) r37Var.b).add(th0Var);
            th0Var.g.set((rhd) r37Var.c);
            yo yoVar = th0Var.o;
            w55 w55Var = (w55) tgdVar.F.get(yoVar);
            z6f.i(w55Var, "Appropriate Api was not requested.");
            if (!w55Var.q() && ygdVar.i.containsKey(yoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(w55Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            jgd jgdVar = new jgd(this, this);
            rgd rgdVar = ygdVar.e;
            rgdVar.sendMessage(rgdVar.obtainMessage(1, jgdVar));
            return th0Var;
        }
    }

    @Override
    public final void a() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void O(Bundle bundle) {
    }

    @Override
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
    }
}
