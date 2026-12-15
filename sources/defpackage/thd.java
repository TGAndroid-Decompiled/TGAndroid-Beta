package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class thd extends BasePendingResult {
    public final Status o;

    public thd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final an9 d(Status status) {
        return this.o;
    }
}
