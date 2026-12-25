package defpackage;

import com.google.android.gms.common.api.Status;
public final class f4e implements vu9 {
    public final byte a;
    public final Status b;

    public f4e(Status status, byte b) {
        this.a = b;
        this.b = status;
    }

    @Override
    public final Status a() {
        byte b = this.a;
        return this.b;
    }
}
