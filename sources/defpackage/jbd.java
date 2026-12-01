package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class jbd implements vbd {
    public final xbd a;

    public jbd(xbd xbdVar) {
        this.a = xbdVar;
    }

    @Override
    public final void I0(int i) {
        xbd xbdVar = this.a;
        xbdVar.h();
        xbdVar.p.C0(i);
    }

    @Override
    public final ug0 c(ug0 ug0Var) {
        xbd xbdVar = this.a;
        try {
            sbd sbdVar = xbdVar.o;
            t07 t07Var = sbdVar.N;
            ((Set) t07Var.b).add(ug0Var);
            ug0Var.g.set((qcd) t07Var.c);
            wn wnVar = ug0Var.o;
            s25 s25Var = (s25) sbdVar.F.get(wnVar);
            t1f.i(s25Var, "Appropriate Api was not requested.");
            if (!s25Var.q() && xbdVar.i.containsKey(wnVar)) {
                ug0Var.o(new Status(17, null, null, null));
                return ug0Var;
            }
            try {
                ug0Var.n(s25Var);
            } catch (DeadObjectException e) {
                ug0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ug0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ug0Var;
        } catch (DeadObjectException unused) {
            ibd ibdVar = new ibd(this, this);
            qbd qbdVar = xbdVar.e;
            qbdVar.sendMessage(qbdVar.obtainMessage(1, ibdVar));
            return ug0Var;
        }
    }

    @Override
    public final boolean p1() {
        xbd xbdVar = this.a;
        xbdVar.o.getClass();
        xbdVar.h();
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
