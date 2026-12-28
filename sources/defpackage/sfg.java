package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class sfg extends BasePendingResult {
    public x6b o;
    public final boolean p;
    public final ai9 q;

    public sfg(ai9 ai9Var, boolean z) {
        super(null);
        this.q = ai9Var;
        this.p = z;
    }

    @Override
    public final km9 d(Status status) {
        return new bfg(status, (byte) 1);
    }

    public abstract void n();

    public final obg o() {
        x6b x6bVar = this.o;
        if (x6bVar == null) {
            x6b x6bVar2 = new x6b(this, (byte) 16);
            this.o = x6bVar2;
            return x6bVar2;
        }
        return x6bVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((zh9) it2.next()).f();
                }
            } else {
                throw ss6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (vag unused) {
            a(new bfg(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
