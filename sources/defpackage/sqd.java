package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class sqd extends BasePendingResult {
    public he9 o;
    public final boolean p;
    public final vg9 q;

    public sqd(vg9 vg9Var, boolean z) {
        super(null);
        this.q = vg9Var;
        this.p = z;
    }

    @Override
    public final kl9 d(Status status) {
        return new bqd(status, (byte) 1);
    }

    public abstract void n();

    public final lmd o() {
        he9 he9Var = this.o;
        if (he9Var == null) {
            he9 he9Var2 = new he9(this, (byte) 26);
            this.o = he9Var2;
            return he9Var2;
        }
        return he9Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((ug9) it2.next()).f();
                }
            } else {
                throw ez6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (rld unused) {
            a(new bqd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
