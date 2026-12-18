package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class q3e extends BasePendingResult {
    public zzb o;
    public final boolean p;
    public final tp9 q;

    public q3e(tp9 tp9Var, boolean z) {
        super(null);
        this.q = tp9Var;
        this.p = z;
    }

    @Override
    public final eu9 d(Status status) {
        return new z2e(status, (byte) 1);
    }

    public abstract void n();

    public final lzd o() {
        zzb zzbVar = this.o;
        if (zzbVar == null) {
            zzb zzbVar2 = new zzb(this, (byte) 12);
            this.o = zzbVar2;
            return zzbVar2;
        }
        return zzbVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((sp9) it2.next()).f();
                }
            } else {
                throw ny6.j(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (tyd unused) {
            a(new z2e(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
