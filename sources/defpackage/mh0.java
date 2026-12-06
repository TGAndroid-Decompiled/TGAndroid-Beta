package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class mh0 extends BasePendingResult implements nh0 {
    public final qo o;
    public final so p;

    public mh0(so soVar, afd afdVar) {
        super(afdVar);
        r4f.i(afdVar, "GoogleApiClient must not be null");
        r4f.i(soVar, "Api must not be null");
        this.o = soVar.b;
        this.p = soVar;
    }

    public abstract void n(c45 c45Var);

    public final void o(Status status) {
        r4f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
