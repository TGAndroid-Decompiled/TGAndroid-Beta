package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class mad extends BasePendingResult {
    public final Status o;

    public mad(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final ch9 d(Status status) {
        return this.o;
    }
}
