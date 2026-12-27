package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class off implements in8 {
    public final BasePendingResult a;
    public final l8b b;

    public off(l8b l8bVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(l8bVar);
        this.b = l8bVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
