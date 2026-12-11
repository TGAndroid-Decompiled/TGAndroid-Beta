package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class erd extends BasePendingResult {
    public ykd o;
    public final boolean p;
    public final ph9 q;

    public erd(ph9 ph9Var, boolean z) {
        super(null);
        this.q = ph9Var;
        this.p = z;
    }

    @Override
    public final wl9 d(Status status) {
        return new nqd(status, (byte) 1);
    }

    public abstract void n();

    public final xmd o() {
        ykd ykdVar = this.o;
        if (ykdVar == null) {
            ykd ykdVar2 = new ykd(this, (byte) 1);
            this.o = ykdVar2;
            return ykdVar2;
        }
        return ykdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((oh9) it2.next()).f();
                }
            } else {
                throw xz6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (dmd unused) {
            a(new nqd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
