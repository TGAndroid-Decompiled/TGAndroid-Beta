package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class t9b extends BasePendingResult {
    public final byte o;

    public t9b(afd afdVar, byte b) {
        super(afdVar);
        this.o = b;
    }

    @Override
    public final kl9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new bqd(status, (byte) 0);
        }
    }
}
