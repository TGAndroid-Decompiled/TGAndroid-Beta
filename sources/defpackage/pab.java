package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class pab extends BasePendingResult {
    public final byte o;

    public pab(tfd tfdVar, byte b) {
        super(tfdVar);
        this.o = b;
    }

    @Override
    public final em9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new uqd(status, (byte) 0);
        }
    }
}
