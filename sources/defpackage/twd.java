package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class twd extends BasePendingResult {
    public rdd o;
    public final boolean p;
    public final sk9 q;

    public twd(sk9 sk9Var, boolean z) {
        super(null);
        this.q = sk9Var;
        this.p = z;
    }

    @Override
    public final cp9 d(Status status) {
        return new cwd(status, (byte) 1);
    }

    public abstract void n();

    public final lsd o() {
        rdd rddVar = this.o;
        if (rddVar == null) {
            rdd rddVar2 = new rdd(this, (byte) 6);
            this.o = rddVar2;
            return rddVar2;
        }
        return rddVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((rk9) it2.next()).f();
                }
            } else {
                throw j47.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (rrd unused) {
            a(new cwd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
