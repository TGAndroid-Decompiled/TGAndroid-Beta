package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class pgd implements gd8 {
    public final BasePendingResult a;
    public final bec b;

    public pgd(bec becVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(becVar);
        this.b = becVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
