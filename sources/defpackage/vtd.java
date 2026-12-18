package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class vtd implements am8 {
    public final BasePendingResult a;
    public final iga b;

    public vtd(iga igaVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(igaVar);
        this.b = igaVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
