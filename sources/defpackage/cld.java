package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class cld extends BasePendingResult {
    public t29 o;
    public final boolean p;
    public final dc9 q;

    public cld(dc9 dc9Var, boolean z) {
        super(null);
        this.q = dc9Var;
        this.p = z;
    }

    @Override
    public final sg9 d(Status status) {
        return new lkd(status, (byte) 1);
    }

    public abstract void n();

    public final vgd o() {
        t29 t29Var = this.o;
        if (t29Var == null) {
            t29 t29Var2 = new t29(this, (byte) 26);
            this.o = t29Var2;
            return t29Var2;
        }
        return t29Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((cc9) it2.next()).f();
                }
            } else {
                throw uv6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (cgd unused) {
            a(new lkd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
