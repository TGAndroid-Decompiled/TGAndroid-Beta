package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class lrd extends BasePendingResult {
    public n19 o;
    public final boolean p;
    public final yh9 q;

    public lrd(yh9 yh9Var, boolean z) {
        super(null);
        this.q = yh9Var;
        this.p = z;
    }

    @Override
    public final em9 d(Status status) {
        return new uqd(status, (byte) 1);
    }

    public abstract void n();

    public final end o() {
        n19 n19Var = this.o;
        if (n19Var == null) {
            n19 n19Var2 = new n19(this, (byte) 29);
            this.o = n19Var2;
            return n19Var2;
        }
        return n19Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((xh9) it2.next()).f();
                }
            } else {
                throw j07.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (kmd unused) {
            a(new uqd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
