package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class ejd implements hf8 {
    public final BasePendingResult a;
    public final qgc b;

    public ejd(qgc qgcVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qgcVar);
        this.b = qgcVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
