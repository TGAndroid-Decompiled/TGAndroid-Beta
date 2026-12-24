package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class uzd {
    public static final int a = 0;

    static {
        uzd.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
