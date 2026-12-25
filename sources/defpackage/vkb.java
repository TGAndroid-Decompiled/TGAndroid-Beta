package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class vkb extends BasePendingResult {
    public final byte o;

    public vkb(itd itdVar, byte b) {
        super(itdVar);
        this.o = b;
    }

    @Override
    public final vu9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new f4e(status, (byte) 0);
        }
    }
}
