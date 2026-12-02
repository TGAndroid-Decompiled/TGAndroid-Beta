package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class mcd implements ycd {
    public final add a;

    public mcd(add addVar) {
        this.a = addVar;
    }

    @Override
    public final void F0(int i) {
        add addVar = this.a;
        addVar.h();
        addVar.p.z0(i);
    }

    @Override
    public final hh0 c(hh0 hh0Var) {
        add addVar = this.a;
        try {
            vcd vcdVar = addVar.o;
            n17 n17Var = vcdVar.N;
            ((Set) n17Var.b).add(hh0Var);
            hh0Var.g.set((tdd) n17Var.c);
            ko koVar = hh0Var.o;
            n35 n35Var = (n35) vcdVar.F.get(koVar);
            v2f.i(n35Var, "Appropriate Api was not requested.");
            if (!n35Var.q() && addVar.i.containsKey(koVar)) {
                hh0Var.o(new Status(17, null, null, null));
                return hh0Var;
            }
            try {
                hh0Var.n(n35Var);
            } catch (DeadObjectException e) {
                hh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                hh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return hh0Var;
        } catch (DeadObjectException unused) {
            lcd lcdVar = new lcd(this, this);
            tcd tcdVar = addVar.e;
            tcdVar.sendMessage(tcdVar.obtainMessage(1, lcdVar));
            return hh0Var;
        }
    }

    @Override
    public final boolean m1() {
        add addVar = this.a;
        addVar.o.getClass();
        addVar.h();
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
