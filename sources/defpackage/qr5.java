package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class qr5 extends ved {
    public qr5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            whd.d(parcel);
            T((Status) whd.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
