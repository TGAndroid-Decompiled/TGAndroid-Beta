package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class hhg implements ac8 {
    public final BasePendingResult a;
    public final k49 b;

    public hhg(k49 k49Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(k49Var);
        this.b = k49Var;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
