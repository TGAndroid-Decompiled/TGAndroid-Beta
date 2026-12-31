package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class drg extends BasePendingResult {
    public ina o;
    public final boolean p;
    public final ie9 q;

    public drg(ie9 ie9Var, boolean z) {
        super(null);
        this.q = ie9Var;
        this.p = z;
    }

    @Override
    public final qi9 d(Status status) {
        return new lqg(status, (byte) 1);
    }

    public abstract void n();

    public final xmg o() {
        ina inaVar = this.o;
        if (inaVar == null) {
            ina inaVar2 = new ina(this, (byte) 18);
            this.o = inaVar2;
            return inaVar2;
        }
        return inaVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((he9) it2.next()).f();
                }
            } else {
                throw zo6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (fmg unused) {
            a(new lqg(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
