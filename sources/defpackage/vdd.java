package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class vdd implements ab8 {
    public final BasePendingResult a;
    public final pob b;

    public vdd(pob pobVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(pobVar);
        this.b = pobVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
