package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class ho5 extends m9d {
    public ho5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ncd.d(parcel);
            T((Status) ncd.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
