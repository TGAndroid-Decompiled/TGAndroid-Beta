package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class tgd implements fhd {
    public final hhd a;

    public tgd(hhd hhdVar) {
        this.a = hhdVar;
    }

    @Override
    public final void J0(int i) {
        hhd hhdVar = this.a;
        hhdVar.h();
        hhdVar.p.c(i);
    }

    @Override
    public final boolean c1() {
        hhd hhdVar = this.a;
        hhdVar.o.getClass();
        hhdVar.h();
        return true;
    }

    @Override
    public final th0 g(th0 th0Var) {
        hhd hhdVar = this.a;
        try {
            chd chdVar = hhdVar.o;
            u37 u37Var = chdVar.N;
            ((Set) u37Var.b).add(th0Var);
            th0Var.g.set((aid) u37Var.c);
            yo yoVar = th0Var.o;
            y55 y55Var = (y55) chdVar.F.get(yoVar);
            j7f.i(y55Var, "Appropriate Api was not requested.");
            if (!y55Var.q() && hhdVar.i.containsKey(yoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(y55Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            sgd sgdVar = new sgd(this, this);
            ahd ahdVar = hhdVar.e;
            ahdVar.sendMessage(ahdVar.obtainMessage(1, sgdVar));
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
