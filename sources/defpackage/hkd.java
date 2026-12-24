package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class hkd implements tkd {
    public final vkd a;

    public hkd(vkd vkdVar) {
        this.a = vkdVar;
    }

    @Override
    public final th0 b(th0 th0Var) {
        vkd vkdVar = this.a;
        try {
            qkd qkdVar = vkdVar.o;
            a57 a57Var = qkdVar.N;
            ((Set) a57Var.b).add(th0Var);
            th0Var.g.set((old) a57Var.c);
            yo yoVar = th0Var.o;
            k65 k65Var = (k65) qkdVar.F.get(yoVar);
            saf.i(k65Var, "Appropriate Api was not requested.");
            if (!k65Var.q() && vkdVar.i.containsKey(yoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(k65Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            gkd gkdVar = new gkd(this, this);
            okd okdVar = vkdVar.e;
            okdVar.sendMessage(okdVar.obtainMessage(1, gkdVar));
            return th0Var;
        }
    }

    @Override
    public final void i(int i) {
        vkd vkdVar = this.a;
        vkdVar.h();
        vkdVar.p.n(i);
    }

    @Override
    public final boolean p() {
        vkd vkdVar = this.a;
        vkdVar.o.getClass();
        vkdVar.h();
        return true;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void d(Bundle bundle) {
    }

    @Override
    public final void q(kv2 kv2Var, ap apVar, boolean z) {
    }
}
