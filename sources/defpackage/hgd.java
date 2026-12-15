package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class hgd extends nfd {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            sfd.b(parcel);
            b((Bundle) sfd.a(parcel));
            return true;
        }
        return false;
    }

    public abstract void b(Bundle bundle);
}
