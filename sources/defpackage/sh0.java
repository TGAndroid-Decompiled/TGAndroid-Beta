package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class sh0 extends BasePendingResult implements th0 {
    public final xo o;
    public final zo p;

    public sh0(zo zoVar, tfd tfdVar) {
        super(tfdVar);
        o5f.i(tfdVar, "GoogleApiClient must not be null");
        o5f.i(zoVar, "Api must not be null");
        this.o = zoVar.b;
        this.p = zoVar;
    }

    public abstract void n(h55 h55Var);

    public final void o(Status status) {
        o5f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
