package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class vnd extends BasePendingResult {
    public nu8 o;
    public final boolean p;
    public final le9 q;

    public vnd(le9 le9Var, boolean z) {
        super(null);
        this.q = le9Var;
        this.p = z;
    }

    @Override
    public final aj9 d(Status status) {
        return new end(status, (byte) 1);
    }

    public abstract void n();

    public final njd o() {
        nu8 nu8Var = this.o;
        if (nu8Var == null) {
            nu8 nu8Var2 = new nu8(this, (byte) 29);
            this.o = nu8Var2;
            return nu8Var2;
        }
        return nu8Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((ke9) it2.next()).f();
                }
            } else {
                throw rw6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (uid unused) {
            a(new end(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
