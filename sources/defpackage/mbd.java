package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class mbd implements a98 {
    public final BasePendingResult a;
    public final nmb b;

    public mbd(nmb nmbVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(nmbVar);
        this.b = nmbVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
