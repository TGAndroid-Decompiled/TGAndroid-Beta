package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class jg0 extends BasePendingResult implements kg0 {
    public final xn o;
    public final zn p;

    public jg0(zn znVar, dbd dbdVar) {
        super(dbdVar);
        r0f.i(dbdVar, "GoogleApiClient must not be null");
        r0f.i(znVar, "Api must not be null");
        this.o = znVar.b;
        this.p = znVar;
    }

    public abstract void n(v15 v15Var);

    public final void o(Status status) {
        r0f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
