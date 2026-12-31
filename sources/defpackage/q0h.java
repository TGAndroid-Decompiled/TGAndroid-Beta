package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class q0h {
    public static final int a = 0;

    static {
        q0h.class.getClassLoader();
    }

    public static void a(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
