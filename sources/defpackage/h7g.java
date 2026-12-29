package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class h7g implements t7g {
    public final v7g a;

    public h7g(v7g v7gVar) {
        this.a = v7gVar;
    }

    @Override
    public final void M(int i) {
        v7g v7gVar = this.a;
        v7gVar.h();
        v7gVar.p.I(i);
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        v7g v7gVar = this.a;
        try {
            q7g q7gVar = v7gVar.o;
            c57 c57Var = q7gVar.Q;
            ((Set) c57Var.b).add(ji0Var);
            ji0Var.g.set((o8g) c57Var.c);
            kp kpVar = ji0Var.o;
            q75 q75Var = (q75) q7gVar.I.get(kpVar);
            ryh.i(q75Var, "Appropriate Api was not requested.");
            if (!q75Var.q() && v7gVar.i.containsKey(kpVar)) {
                ji0Var.o(new Status(17, null, null, null));
                return ji0Var;
            }
            try {
                ji0Var.n(q75Var);
            } catch (DeadObjectException e) {
                ji0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ji0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ji0Var;
        } catch (DeadObjectException unused) {
            g7g g7gVar = new g7g(this, this);
            o7g o7gVar = v7gVar.e;
            o7gVar.sendMessage(o7gVar.obtainMessage(1, g7gVar));
            return ji0Var;
        }
    }

    @Override
    public final boolean k0() {
        v7g v7gVar = this.a;
        v7gVar.o.getClass();
        v7gVar.h();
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
    public final void p0(wu2 wu2Var, mp mpVar, boolean z) {
    }
}
