package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class s9g implements wg8 {
    public final BasePendingResult a;
    public final uk9 b;

    public s9g(uk9 uk9Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(uk9Var);
        this.b = uk9Var;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
