package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class ji0 extends BasePendingResult implements ki0 {
    public final kp o;
    public final mp p;

    public ji0(mp mpVar, b8g b8gVar) {
        super(b8gVar);
        ryh.i(b8gVar, "GoogleApiClient must not be null");
        ryh.i(mpVar, "Api must not be null");
        this.o = mpVar.b;
        this.p = mpVar;
    }

    public abstract void n(q75 q75Var);

    public final void o(Status status) {
        ryh.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
