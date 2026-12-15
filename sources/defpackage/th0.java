package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    public th0(ap apVar, ehd ehdVar) {
        super(ehdVar);
        z6f.i(ehdVar, "GoogleApiClient must not be null");
        z6f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(w55 w55Var);

    public final void o(Status status) {
        z6f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
