package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public abstract class di0 extends BasePendingResult implements ei0 {
    public final mp o;
    public final op p;

    public di0(op opVar, rfg rfgVar) {
        super(rfgVar);
        z6i.i(rfgVar, "GoogleApiClient must not be null");
        z6i.i(opVar, "Api must not be null");
        this.o = opVar.b;
        this.p = opVar;
    }

    public abstract void n(w45 w45Var);

    public final void o(Status status) {
        z6i.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
