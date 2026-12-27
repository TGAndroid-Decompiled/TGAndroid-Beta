package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class pcf extends tbf {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            ybf.b(parcel);
            b((Bundle) ybf.a(parcel));
            return true;
        }
        return false;
    }

    public abstract void b(Bundle bundle);
}
