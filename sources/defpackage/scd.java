package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class scd extends BasePendingResult {
    public final Status o;

    public scd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final aj9 d(Status status) {
        return this.o;
    }
}
