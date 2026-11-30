package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class jg0 extends BasePendingResult implements kg0 {
    public final wn o;
    public final yn p;

    public jg0(yn ynVar, l9d l9dVar) {
        super(l9dVar);
        vye.i(l9dVar, "GoogleApiClient must not be null");
        vye.i(ynVar, "Api must not be null");
        this.o = ynVar.b;
        this.p = ynVar;
    }

    public abstract void n(a15 a15Var);

    public final void o(Status status) {
        vye.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
