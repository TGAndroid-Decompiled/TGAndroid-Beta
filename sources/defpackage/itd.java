package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class itd extends BasePendingResult {
    public cjd o;
    public final boolean p;
    public final vi9 q;

    public itd(vi9 vi9Var, boolean z) {
        super(null);
        this.q = vi9Var;
        this.p = z;
    }

    @Override
    public final en9 d(Status status) {
        return new rsd(status, (byte) 1);
    }

    public abstract void n();

    public final bpd o() {
        cjd cjdVar = this.o;
        if (cjdVar == null) {
            cjd cjdVar2 = new cjd(this, (byte) 3);
            this.o = cjdVar2;
            return cjdVar2;
        }
        return cjdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((ui9) it2.next()).f();
                }
            } else {
                throw e37.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (hod unused) {
            a(new rsd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
