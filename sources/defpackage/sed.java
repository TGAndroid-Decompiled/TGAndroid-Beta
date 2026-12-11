package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class sed implements efd {
    public final gfd a;

    public sed(gfd gfdVar) {
        this.a = gfdVar;
    }

    @Override
    public final void F0(int i) {
        gfd gfdVar = this.a;
        gfdVar.h();
        gfdVar.p.z0(i);
    }

    @Override
    public final th0 c(th0 th0Var) {
        gfd gfdVar = this.a;
        try {
            bfd bfdVar = gfdVar.o;
            w27 w27Var = bfdVar.N;
            ((Set) w27Var.b).add(th0Var);
            th0Var.g.set((zfd) w27Var.c);
            xo xoVar = th0Var.o;
            h55 h55Var = (h55) bfdVar.F.get(xoVar);
            f5f.i(h55Var, "Appropriate Api was not requested.");
            if (!h55Var.q() && gfdVar.i.containsKey(xoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(h55Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            red redVar = new red(this, this);
            zed zedVar = gfdVar.e;
            zedVar.sendMessage(zedVar.obtainMessage(1, redVar));
            return th0Var;
        }
    }

    @Override
    public final boolean g1() {
        gfd gfdVar = this.a;
        gfdVar.o.getClass();
        gfdVar.h();
        return true;
    }

    @Override
    public final void F1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void I(Bundle bundle) {
    }

    @Override
    public final void r1(av2 av2Var, zo zoVar, boolean z) {
    }
}
