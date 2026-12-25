package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class s7e {
    public static final int a = 0;

    static {
        s7e.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
