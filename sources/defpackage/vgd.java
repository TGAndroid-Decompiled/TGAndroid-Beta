package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class vgd implements hhd {
    public final jhd a;

    public vgd(jhd jhdVar) {
        this.a = jhdVar;
    }

    @Override
    public final void J0(int i) {
        jhd jhdVar = this.a;
        jhdVar.h();
        jhdVar.p.c(i);
    }

    @Override
    public final boolean c1() {
        jhd jhdVar = this.a;
        jhdVar.o.getClass();
        jhdVar.h();
        return true;
    }

    @Override
    public final th0 g(th0 th0Var) {
        jhd jhdVar = this.a;
        try {
            ehd ehdVar = jhdVar.o;
            v37 v37Var = ehdVar.N;
            ((Set) v37Var.b).add(th0Var);
            th0Var.g.set((cid) v37Var.c);
            yo yoVar = th0Var.o;
            z55 z55Var = (z55) ehdVar.F.get(yoVar);
            l7f.i(z55Var, "Appropriate Api was not requested.");
            if (!z55Var.q() && jhdVar.i.containsKey(yoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(z55Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            ugd ugdVar = new ugd(this, this);
            chd chdVar = jhdVar.e;
            chdVar.sendMessage(chdVar.obtainMessage(1, ugdVar));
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
