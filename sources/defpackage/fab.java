package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class fab extends BasePendingResult {
    public final byte o;

    public fab(h4g h4gVar, byte b) {
        super(h4gVar);
        this.o = b;
    }

    @Override
    public final km9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new bfg(status, (byte) 0);
        }
    }
}
