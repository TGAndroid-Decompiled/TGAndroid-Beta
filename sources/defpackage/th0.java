package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    public th0(ap apVar, rhd rhdVar) {
        super(rhdVar);
        n7f.i(rhdVar, "GoogleApiClient must not be null");
        n7f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(b65 b65Var);

    public final void o(Status status) {
        n7f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
