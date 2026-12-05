package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class aed implements med {
    public final oed a;

    public aed(oed oedVar) {
        this.a = oedVar;
    }

    @Override
    public final void G0(int i) {
        oed oedVar = this.a;
        oedVar.h();
        oedVar.p.A0(i);
    }

    @Override
    public final ih0 c(ih0 ih0Var) {
        oed oedVar = this.a;
        try {
            jed jedVar = oedVar.o;
            y17 y17Var = jedVar.N;
            ((Set) y17Var.b).add(ih0Var);
            ih0Var.g.set((hfd) y17Var.c);
            lo loVar = ih0Var.o;
            w35 w35Var = (w35) jedVar.F.get(loVar);
            n4f.i(w35Var, "Appropriate Api was not requested.");
            if (!w35Var.q() && oedVar.i.containsKey(loVar)) {
                ih0Var.o(new Status(17, null, null, null));
                return ih0Var;
            }
            try {
                ih0Var.n(w35Var);
            } catch (DeadObjectException e) {
                ih0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ih0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ih0Var;
        } catch (DeadObjectException unused) {
            zdd zddVar = new zdd(this, this);
            hed hedVar = oedVar.e;
            hedVar.sendMessage(hedVar.obtainMessage(1, zddVar));
            return ih0Var;
        }
    }

    @Override
    public final boolean n1() {
        oed oedVar = this.a;
        oedVar.o.getClass();
        oedVar.h();
        return true;
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void y1(su2 su2Var, no noVar, boolean z) {
    }
}
