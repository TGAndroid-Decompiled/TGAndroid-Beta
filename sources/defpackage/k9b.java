package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class k9b extends BasePendingResult {
    public final byte o;

    public k9b(ued uedVar, byte b) {
        super(uedVar);
        this.o = b;
    }

    @Override
    public final zk9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new xpd(status, (byte) 0);
        }
    }
}
