package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class fi0 extends BasePendingResult implements gi0 {
    public final zo o;
    public final bp p;

    public fi0(bp bpVar, esd esdVar) {
        super(esdVar);
        mif.i(esdVar, "GoogleApiClient must not be null");
        mif.i(bpVar, "Api must not be null");
        this.o = bpVar.b;
        this.p = bpVar;
    }

    public abstract void n(oa5 oa5Var);

    public final void o(Status status) {
        mif.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
