package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    public th0(ap apVar, nhd nhdVar) {
        super(nhdVar);
        j7f.i(nhdVar, "GoogleApiClient must not be null");
        j7f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(y55 y55Var);

    public final void o(Status status) {
        j7f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
