package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class s4b extends BasePendingResult {
    public final byte o;

    public s4b(l9d l9dVar, byte b) {
        super(l9dVar);
        this.o = b;
    }

    @Override
    public final sg9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new lkd(status, (byte) 0);
        }
    }
}
