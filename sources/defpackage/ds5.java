package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class ds5 extends hid {
    public ds5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ild.d(parcel);
            T((Status) ild.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
