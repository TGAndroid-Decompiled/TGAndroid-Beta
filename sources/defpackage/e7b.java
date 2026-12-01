package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class e7b extends BasePendingResult {
    public final byte o;

    public e7b(hcd hcdVar, byte b) {
        super(hcdVar);
        this.o = b;
    }

    @Override
    public final dj9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new ind(status, (byte) 0);
        }
    }
}
