package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class oqd extends BasePendingResult {
    public hkd o;
    public final boolean p;
    public final kg9 q;

    public oqd(kg9 kg9Var, boolean z) {
        super(null);
        this.q = kg9Var;
        this.p = z;
    }

    @Override
    public final zk9 d(Status status) {
        return new xpd(status, (byte) 1);
    }

    public abstract void n();

    public final gmd o() {
        hkd hkdVar = this.o;
        if (hkdVar == null) {
            hkd hkdVar2 = new hkd(this, (byte) 1);
            this.o = hkdVar2;
            return hkdVar2;
        }
        return hkdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((jg9) it2.next()).f();
                }
            } else {
                throw wx6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (mld unused) {
            a(new xpd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
