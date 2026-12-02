package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class hh0 extends BasePendingResult implements ih0 {
    public final ko o;
    public final mo p;

    public hh0(mo moVar, gdd gddVar) {
        super(gddVar);
        v2f.i(gddVar, "GoogleApiClient must not be null");
        v2f.i(moVar, "Api must not be null");
        this.o = moVar.b;
        this.p = moVar;
    }

    public abstract void n(n35 n35Var);

    public final void o(Status status) {
        v2f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
