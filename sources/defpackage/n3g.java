package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class n3g implements z3g {
    public final b4g a;

    public n3g(b4g b4gVar) {
        this.a = b4gVar;
    }

    @Override
    public final void M(int i) {
        b4g b4gVar = this.a;
        b4gVar.h();
        b4gVar.p.I(i);
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        b4g b4gVar = this.a;
        try {
            w3g w3gVar = b4gVar.o;
            v37 v37Var = w3gVar.Q;
            ((Set) v37Var.b).add(ji0Var);
            ji0Var.g.set((u4g) v37Var.c);
            kp kpVar = ji0Var.o;
            p75 p75Var = (p75) w3gVar.I.get(kpVar);
            dvh.i(p75Var, "Appropriate Api was not requested.");
            if (!p75Var.q() && b4gVar.i.containsKey(kpVar)) {
                ji0Var.o(new Status(17, null, null, null));
                return ji0Var;
            }
            try {
                ji0Var.n(p75Var);
            } catch (DeadObjectException e) {
                ji0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ji0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ji0Var;
        } catch (DeadObjectException unused) {
            m3g m3gVar = new m3g(this, this);
            u3g u3gVar = b4gVar.e;
            u3gVar.sendMessage(u3gVar.obtainMessage(1, m3gVar));
            return ji0Var;
        }
    }

    @Override
    public final boolean j0() {
        b4g b4gVar = this.a;
        b4gVar.o.getClass();
        b4gVar.h();
        return true;
    }

    @Override
    public final void d() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void i(Bundle bundle) {
    }

    @Override
    public final void p0(vu2 vu2Var, mp mpVar, boolean z) {
    }
}
