package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class mjg extends BasePendingResult {
    public q8b o;
    public final boolean p;
    public final sj9 q;

    public mjg(sj9 sj9Var, boolean z) {
        super(null);
        this.q = sj9Var;
        this.p = z;
    }

    @Override
    public final do9 d(Status status) {
        return new vig(status, (byte) 1);
    }

    public abstract void n();

    public final ifg o() {
        q8b q8bVar = this.o;
        if (q8bVar == null) {
            q8b q8bVar2 = new q8b(this, (byte) 16);
            this.o = q8bVar2;
            return q8bVar2;
        }
        return q8bVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((rj9) it2.next()).f();
                }
            } else {
                throw zt6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (peg unused) {
            a(new vig(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
