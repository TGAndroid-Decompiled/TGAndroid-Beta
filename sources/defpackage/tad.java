package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class tad extends z9d {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            ead.b(parcel);
            b((Bundle) ead.a(parcel));
            return true;
        }
        return false;
    }

    public abstract void b(Bundle bundle);
}
