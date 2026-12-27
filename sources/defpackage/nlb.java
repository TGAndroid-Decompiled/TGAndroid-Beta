package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class nlb extends BasePendingResult {
    public final byte o;

    public nlb(xdf xdfVar, byte b) {
        super(xdfVar);
        this.o = b;
    }

    @Override
    public final qv9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new vof(status, (byte) 0);
        }
    }
}
