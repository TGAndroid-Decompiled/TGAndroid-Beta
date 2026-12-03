package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
public abstract class cp5 extends lad {
    public cp5() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    public abstract void T(Status status);

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            mdd.d(parcel);
            T((Status) mdd.a(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
