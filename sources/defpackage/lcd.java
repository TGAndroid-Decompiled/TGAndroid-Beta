package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class lcd implements xcd {
    public final zcd a;

    public lcd(zcd zcdVar) {
        this.a = zcdVar;
    }

    @Override
    public final void F0(int i) {
        zcd zcdVar = this.a;
        zcdVar.h();
        zcdVar.p.z0(i);
    }

    @Override
    public final hh0 c(hh0 hh0Var) {
        zcd zcdVar = this.a;
        try {
            ucd ucdVar = zcdVar.o;
            m17 m17Var = ucdVar.N;
            ((Set) m17Var.b).add(hh0Var);
            hh0Var.g.set((sdd) m17Var.c);
            ko koVar = hh0Var.o;
            m35 m35Var = (m35) ucdVar.F.get(koVar);
            u2f.i(m35Var, "Appropriate Api was not requested.");
            if (!m35Var.q() && zcdVar.i.containsKey(koVar)) {
                hh0Var.o(new Status(17, null, null, null));
                return hh0Var;
            }
            try {
                hh0Var.n(m35Var);
            } catch (DeadObjectException e) {
                hh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                hh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return hh0Var;
        } catch (DeadObjectException unused) {
            kcd kcdVar = new kcd(this, this);
            scd scdVar = zcdVar.e;
            scdVar.sendMessage(scdVar.obtainMessage(1, kcdVar));
            return hh0Var;
        }
    }

    @Override
    public final boolean m1() {
        zcd zcdVar = this.a;
        zcdVar.o.getClass();
        zcdVar.h();
        return true;
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void x1(ru2 ru2Var, mo moVar, boolean z) {
    }
}
