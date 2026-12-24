package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class f6e extends BasePendingResult {
    public jxd o;
    public final boolean p;
    public final lr9 q;

    public f6e(lr9 lr9Var, boolean z) {
        super(null);
        this.q = lr9Var;
        this.p = z;
    }

    @Override
    public final vv9 d(Status status) {
        return new o5e(status, (byte) 1);
    }

    public abstract void n();

    public final z1e o() {
        jxd jxdVar = this.o;
        if (jxdVar == null) {
            jxd jxdVar2 = new jxd(this, (byte) 2);
            this.o = jxdVar2;
            return jxdVar2;
        }
        return jxdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((kr9) it2.next()).f();
                }
            } else {
                throw yz6.j(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (h1e unused) {
            a(new o5e(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
