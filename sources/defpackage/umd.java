package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class umd extends BasePendingResult {
    public d39 o;
    public final boolean p;
    public final kd9 q;

    public umd(kd9 kd9Var, boolean z) {
        super(null);
        this.q = kd9Var;
        this.p = z;
    }

    @Override
    public final zh9 d(Status status) {
        return new dmd(status, (byte) 1);
    }

    public abstract void n();

    public final nid o() {
        d39 d39Var = this.o;
        if (d39Var == null) {
            d39 d39Var2 = new d39(this, (byte) 27);
            this.o = d39Var2;
            return d39Var2;
        }
        return d39Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((jd9) it2.next()).f();
                }
            } else {
                throw uv6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (uhd unused) {
            a(new dmd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
