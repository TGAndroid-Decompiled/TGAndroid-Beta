package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class jp5 extends acd {
    public jp5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            bfd.d(parcel);
            T((Status) bfd.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
