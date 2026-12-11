package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class bgd extends BasePendingResult {
    public final Status o;

    public bgd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final wl9 d(Status status) {
        return this.o;
    }
}
