package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class d7b extends BasePendingResult {
    public final byte o;

    public d7b(gcd gcdVar, byte b) {
        super(gcdVar);
        this.o = b;
    }

    @Override
    public final dj9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new hnd(status, (byte) 0);
        }
    }
}
