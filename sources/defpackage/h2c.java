package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum h2c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<h2c> CREATOR = new bnd((byte) 8);
    public final String a;

    h2c(String str) {
        this.a = str;
    }

    public static h2c a(String str) {
        h2c[] values;
        for (h2c h2cVar : values()) {
            if (str.equals(h2cVar.a)) {
                return h2cVar;
            }
        }
        throw new Exception(ah4.y("TokenBindingStatus ", str, " not supported"));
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
