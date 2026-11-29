package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class old extends BasePendingResult {
    public e29 o;
    public final boolean p;
    public final nc9 q;

    public old(nc9 nc9Var, boolean z) {
        super(null);
        this.q = nc9Var;
        this.p = z;
    }

    @Override
    public final ch9 d(Status status) {
        return new xkd(status, (byte) 1);
    }

    public abstract void n();

    public final hhd o() {
        e29 e29Var = this.o;
        if (e29Var == null) {
            e29 e29Var2 = new e29(this, (byte) 27);
            this.o = e29Var2;
            return e29Var2;
        }
        return e29Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((mc9) it2.next()).f();
                }
            } else {
                throw ow6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (ogd unused) {
            a(new xkd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
