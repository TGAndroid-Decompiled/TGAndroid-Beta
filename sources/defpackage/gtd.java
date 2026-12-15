package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class gtd extends BasePendingResult {
    public ajd o;
    public final boolean p;
    public final ui9 q;

    public gtd(ui9 ui9Var, boolean z) {
        super(null);
        this.q = ui9Var;
        this.p = z;
    }

    @Override
    public final dn9 d(Status status) {
        return new psd(status, (byte) 1);
    }

    public abstract void n();

    public final zod o() {
        ajd ajdVar = this.o;
        if (ajdVar == null) {
            ajd ajdVar2 = new ajd(this, (byte) 3);
            this.o = ajdVar2;
            return ajdVar2;
        }
        return ajdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((ti9) it2.next()).f();
                }
            } else {
                throw d37.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (fod unused) {
            a(new psd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
