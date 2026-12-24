package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class ulb extends BasePendingResult {
    public final byte o;

    public ulb(rud rudVar, byte b) {
        super(rudVar);
        this.o = b;
    }

    @Override
    public final vv9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new o5e(status, (byte) 0);
        }
    }
}
