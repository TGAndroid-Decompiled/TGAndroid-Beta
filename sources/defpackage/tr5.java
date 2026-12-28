package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class tr5 extends n1g {
    public tr5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            o4g.d(parcel);
            T((Status) o4g.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
