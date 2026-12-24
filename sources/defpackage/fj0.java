package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class fj0 extends BasePendingResult implements gj0 {
    public final zp o;
    public final bq p;

    public fj0(bq bqVar, rud rudVar) {
        super(rudVar);
        zkf.i(rudVar, "GoogleApiClient must not be null");
        zkf.i(bqVar, "Api must not be null");
        this.o = bqVar.b;
        this.p = bqVar;
    }

    public abstract void n(yb5 yb5Var);

    public final void o(Status status) {
        zkf.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
