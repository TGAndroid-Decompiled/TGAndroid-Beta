package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class mpf extends BasePendingResult {
    public tee o;
    public final boolean p;
    public final fr9 q;

    public mpf(fr9 fr9Var, boolean z) {
        super(null);
        this.q = fr9Var;
        this.p = z;
    }

    @Override
    public final qv9 d(Status status) {
        return new vof(status, (byte) 1);
    }

    public abstract void n();

    public final glf o() {
        tee teeVar = this.o;
        if (teeVar == null) {
            tee teeVar2 = new tee(this, (byte) 8);
            this.o = teeVar2;
            return teeVar2;
        }
        return teeVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((er9) it2.next()).f();
                }
            } else {
                throw qz6.k(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (okf unused) {
            a(new vof(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
