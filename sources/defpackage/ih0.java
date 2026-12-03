package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class ih0 extends BasePendingResult implements jh0 {
    public final lo o;
    public final no p;

    public ih0(no noVar, fdd fddVar) {
        super(fddVar);
        u2f.i(fddVar, "GoogleApiClient must not be null");
        u2f.i(noVar, "Api must not be null");
        this.o = noVar.b;
        this.p = noVar;
    }

    public abstract void n(o35 o35Var);

    public final void o(Status status) {
        u2f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
