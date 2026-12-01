package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class ug0 extends BasePendingResult implements vg0 {
    public final wn o;
    public final yn p;

    public ug0(yn ynVar, gcd gcdVar) {
        super(gcdVar);
        w1f.i(gcdVar, "GoogleApiClient must not be null");
        w1f.i(ynVar, "Api must not be null");
        this.o = ynVar.b;
        this.p = ynVar;
    }

    public abstract void n(t25 t25Var);

    public final void o(Status status) {
        w1f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
