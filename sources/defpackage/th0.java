package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    public th0(ap apVar, bld bldVar) {
        super(bldVar);
        raf.i(bldVar, "GoogleApiClient must not be null");
        raf.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(k65 k65Var);

    public final void o(Status status) {
        raf.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
