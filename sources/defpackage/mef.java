package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class mef extends BasePendingResult {
    public final Status o;

    public mef(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final qv9 d(Status status) {
        return this.o;
    }
}
