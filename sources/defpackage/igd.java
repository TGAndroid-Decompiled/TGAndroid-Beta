package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class igd extends BasePendingResult {
    public final Status o;

    public igd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final em9 d(Status status) {
        return this.o;
    }
}
