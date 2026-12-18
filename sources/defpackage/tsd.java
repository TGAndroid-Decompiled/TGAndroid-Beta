package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class tsd extends BasePendingResult {
    public final Status o;

    public tsd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final eu9 d(Status status) {
        return this.o;
    }
}
