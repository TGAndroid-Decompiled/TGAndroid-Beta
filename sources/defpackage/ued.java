package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class ued implements qb8 {
    public final BasePendingResult a;
    public final pib b;

    public ued(pib pibVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(pibVar);
        this.b = pibVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
