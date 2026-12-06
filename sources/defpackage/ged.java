package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class ged implements sed {
    public final ued a;

    public ged(ued uedVar) {
        this.a = uedVar;
    }

    @Override
    public final void E0(int i) {
        ued uedVar = this.a;
        uedVar.h();
        uedVar.p.y0(i);
    }

    @Override
    public final mh0 c(mh0 mh0Var) {
        ued uedVar = this.a;
        try {
            ped pedVar = uedVar.o;
            e27 e27Var = pedVar.N;
            ((Set) e27Var.b).add(mh0Var);
            mh0Var.g.set((nfd) e27Var.c);
            qo qoVar = mh0Var.o;
            c45 c45Var = (c45) pedVar.F.get(qoVar);
            r4f.i(c45Var, "Appropriate Api was not requested.");
            if (!c45Var.q() && uedVar.i.containsKey(qoVar)) {
                mh0Var.o(new Status(17, null, null, null));
                return mh0Var;
            }
            try {
                mh0Var.n(c45Var);
            } catch (DeadObjectException e) {
                mh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                mh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return mh0Var;
        } catch (DeadObjectException unused) {
            fed fedVar = new fed(this, this);
            ned nedVar = uedVar.e;
            nedVar.sendMessage(nedVar.obtainMessage(1, fedVar));
            return mh0Var;
        }
    }

    @Override
    public final boolean f1() {
        ued uedVar = this.a;
        uedVar.o.getClass();
        uedVar.h();
        return true;
    }

    @Override
    public final void G1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h(Bundle bundle) {
    }

    @Override
    public final void q1(wu2 wu2Var, so soVar, boolean z) {
    }
}
