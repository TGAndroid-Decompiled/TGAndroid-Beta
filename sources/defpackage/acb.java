package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class acb extends BasePendingResult {
    public final byte o;

    public acb(nhd nhdVar, byte b) {
        super(nhdVar);
        this.o = b;
    }

    @Override
    public final dn9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new psd(status, (byte) 0);
        }
    }
}
