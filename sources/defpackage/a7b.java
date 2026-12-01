package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class a7b extends BasePendingResult {
    public final byte o;

    public a7b(dcd dcdVar, byte b) {
        super(dcdVar);
        this.o = b;
    }

    @Override
    public final aj9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new end(status, (byte) 0);
        }
    }
}
