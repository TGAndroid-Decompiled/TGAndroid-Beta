package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class sbd extends BasePendingResult {
    public final Status o;

    public sbd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final zh9 d(Status status) {
        return this.o;
    }
}
