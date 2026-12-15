package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class ktd extends BasePendingResult {
    public ejd o;
    public final boolean p;
    public final xi9 q;

    public ktd(xi9 xi9Var, boolean z) {
        super(null);
        this.q = xi9Var;
        this.p = z;
    }

    @Override
    public final gn9 d(Status status) {
        return new tsd(status, (byte) 1);
    }

    public abstract void n();

    public final dpd o() {
        ejd ejdVar = this.o;
        if (ejdVar == null) {
            ejd ejdVar2 = new ejd(this, (byte) 3);
            this.o = ejdVar2;
            return ejdVar2;
        }
        return ejdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((wi9) it2.next()).f();
                }
            } else {
                throw g37.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (jod unused) {
            a(new tsd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
