package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class udd extends BasePendingResult {
    public final Status o;

    public udd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final sj9 d(Status status) {
        return this.o;
    }
}
