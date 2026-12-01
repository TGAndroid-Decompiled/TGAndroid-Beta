package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class mbd implements ybd {
    public final acd a;

    public mbd(acd acdVar) {
        this.a = acdVar;
    }

    @Override
    public final void I0(int i) {
        acd acdVar = this.a;
        acdVar.h();
        acdVar.p.C0(i);
    }

    @Override
    public final ug0 c(ug0 ug0Var) {
        acd acdVar = this.a;
        try {
            vbd vbdVar = acdVar.o;
            u07 u07Var = vbdVar.N;
            ((Set) u07Var.b).add(ug0Var);
            ug0Var.g.set((tcd) u07Var.c);
            wn wnVar = ug0Var.o;
            t25 t25Var = (t25) vbdVar.F.get(wnVar);
            w1f.i(t25Var, "Appropriate Api was not requested.");
            if (!t25Var.q() && acdVar.i.containsKey(wnVar)) {
                ug0Var.o(new Status(17, null, null, null));
                return ug0Var;
            }
            try {
                ug0Var.n(t25Var);
            } catch (DeadObjectException e) {
                ug0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ug0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ug0Var;
        } catch (DeadObjectException unused) {
            lbd lbdVar = new lbd(this, this);
            tbd tbdVar = acdVar.e;
            tbdVar.sendMessage(tbdVar.obtainMessage(1, lbdVar));
            return ug0Var;
        }
    }

    @Override
    public final boolean p1() {
        acd acdVar = this.a;
        acdVar.o.getClass();
        acdVar.h();
        return true;
    }

    @Override
    public final void K1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void A1(zt2 zt2Var, yn ynVar, boolean z) {
    }
}
