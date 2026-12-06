package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class pfd extends BasePendingResult {
    public final Status o;

    public pfd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final kl9 d(Status status) {
        return this.o;
    }
}
