package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    public th0(ap apVar, phd phdVar) {
        super(phdVar);
        l7f.i(phdVar, "GoogleApiClient must not be null");
        l7f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(z55 z55Var);

    public final void o(Status status) {
        l7f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
