package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class bcb extends BasePendingResult {
    public final byte o;

    public bcb(phd phdVar, byte b) {
        super(phdVar);
        this.o = b;
    }

    @Override
    public final en9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new rsd(status, (byte) 0);
        }
    }
}
