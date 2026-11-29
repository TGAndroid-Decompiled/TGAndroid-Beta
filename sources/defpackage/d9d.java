package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class d9d implements p9d {
    public final r9d a;

    public d9d(r9d r9dVar) {
        this.a = r9dVar;
    }

    @Override
    public final void F0(int i) {
        r9d r9dVar = this.a;
        r9dVar.h();
        r9dVar.p.z0(i);
    }

    @Override
    public final kh0 c(kh0 kh0Var) {
        r9d r9dVar = this.a;
        try {
            m9d m9dVar = r9dVar.o;
            nz6 nz6Var = m9dVar.N;
            ((Set) nz6Var.b).add(kh0Var);
            kh0Var.g.set((kad) nz6Var.c);
            yo yoVar = kh0Var.o;
            w15 w15Var = (w15) m9dVar.F.get(yoVar);
            hze.i(w15Var, "Appropriate Api was not requested.");
            if (!w15Var.q() && r9dVar.i.containsKey(yoVar)) {
                kh0Var.o(new Status(17, null, null, null));
                return kh0Var;
            }
            try {
                kh0Var.n(w15Var);
            } catch (DeadObjectException e) {
                kh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                kh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return kh0Var;
        } catch (DeadObjectException unused) {
            c9d c9dVar = new c9d(this, this);
            k9d k9dVar = r9dVar.e;
            k9dVar.sendMessage(k9dVar.obtainMessage(1, c9dVar));
            return kh0Var;
        }
    }

    @Override
    public final boolean m1() {
        r9d r9dVar = this.a;
        r9dVar.o.getClass();
        r9dVar.h();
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
    public final void x1(cu2 cu2Var, ap apVar, boolean z) {
    }
}
