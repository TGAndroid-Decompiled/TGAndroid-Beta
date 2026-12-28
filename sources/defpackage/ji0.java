package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class ji0 extends BasePendingResult implements ki0 {
    public final kp o;
    public final mp p;

    public ji0(mp mpVar, h4g h4gVar) {
        super(h4gVar);
        dvh.i(h4gVar, "GoogleApiClient must not be null");
        dvh.i(mpVar, "Api must not be null");
        this.o = mpVar.b;
        this.p = mpVar;
    }

    public abstract void n(p75 p75Var);

    public final void o(Status status) {
        dvh.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
