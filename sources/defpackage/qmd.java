package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class qmd implements yg8 {
    public final BasePendingResult a;
    public final zob b;

    public qmd(zob zobVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(zobVar);
        this.b = zobVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
