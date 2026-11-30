package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class r8d implements d9d {
    public final f9d a;

    public r8d(f9d f9dVar) {
        this.a = f9dVar;
    }

    @Override
    public final void F0(int i) {
        f9d f9dVar = this.a;
        f9dVar.h();
        f9dVar.p.z0(i);
    }

    @Override
    public final jg0 c(jg0 jg0Var) {
        f9d f9dVar = this.a;
        try {
            a9d a9dVar = f9dVar.o;
            uy6 uy6Var = a9dVar.N;
            ((Set) uy6Var.b).add(jg0Var);
            jg0Var.g.set((y9d) uy6Var.c);
            wn wnVar = jg0Var.o;
            a15 a15Var = (a15) a9dVar.F.get(wnVar);
            vye.i(a15Var, "Appropriate Api was not requested.");
            if (!a15Var.q() && f9dVar.i.containsKey(wnVar)) {
                jg0Var.o(new Status(17, null, null, null));
                return jg0Var;
            }
            try {
                jg0Var.n(a15Var);
            } catch (DeadObjectException e) {
                jg0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                jg0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return jg0Var;
        } catch (DeadObjectException unused) {
            q8d q8dVar = new q8d(this, this);
            y8d y8dVar = f9dVar.e;
            y8dVar.sendMessage(y8dVar.obtainMessage(1, q8dVar));
            return jg0Var;
        }
    }

    @Override
    public final boolean m1() {
        f9d f9dVar = this.a;
        f9dVar.o.getClass();
        f9dVar.h();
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
    public final void x1(ft2 ft2Var, yn ynVar, boolean z) {
    }
}
