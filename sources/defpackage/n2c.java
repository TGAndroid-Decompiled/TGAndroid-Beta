package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum n2c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<n2c> CREATOR = new ind((byte) 8);
    public final String a;

    n2c(String str) {
        this.a = str;
    }

    public static n2c a(String str) {
        n2c[] values;
        for (n2c n2cVar : values()) {
            if (str.equals(n2cVar.a)) {
                return n2cVar;
            }
        }
        throw new Exception(bh4.y("TokenBindingStatus ", str, " not supported"));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
