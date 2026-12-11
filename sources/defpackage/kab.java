package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class kab extends BasePendingResult {
    public final byte o;

    public kab(mfd mfdVar, byte b) {
        super(mfdVar);
        this.o = b;
    }

    @Override
    public final wl9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new nqd(status, (byte) 0);
        }
    }
}
