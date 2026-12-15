package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class dcb extends BasePendingResult {
    public final byte o;

    public dcb(rhd rhdVar, byte b) {
        super(rhdVar);
        this.o = b;
    }

    @Override
    public final gn9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new tsd(status, (byte) 0);
        }
    }
}
