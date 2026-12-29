package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class vr5 extends h5g {
    public vr5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            i8g.d(parcel);
            T((Status) i8g.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
